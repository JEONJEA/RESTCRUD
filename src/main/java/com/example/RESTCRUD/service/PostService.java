package com.example.RESTCRUD.service;

import com.example.RESTCRUD.domain.Member;
import com.example.RESTCRUD.domain.Post;
import com.example.RESTCRUD.dto.PostRequestDto;
import com.example.RESTCRUD.repository.MemberRepository;
import com.example.RESTCRUD.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final MemberRepository memberRepository;
    private final PostRepository postRepository;

    // 게시글 작성
    @Transactional
    public Long create(PostRequestDto postRequestDto) {
        Member member = memberRepository.findById(postRequestDto.getMemberId())
                .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않는다"));

        Post post = Post.builder()
                .title(postRequestDto.getTitle())
                .content(postRequestDto.getContent())
                .member(member)
                .build();

        return postRepository.save(post).getPid();
    }

    // 게시글 조회
    @Transactional(readOnly = true)
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    // 게시글 수정
    @Transactional
    public void update(Long id, String title, String content) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글이 없음"));

        post.update(title, content);
    }

    // 게시글 삭제
    @Transactional
    public void delete(Long id) {
        postRepository.deleteById(id);
    }

}
