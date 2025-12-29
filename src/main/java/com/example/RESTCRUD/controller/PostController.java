package com.example.RESTCRUD.controller;

import com.example.RESTCRUD.dto.PostRequestDto;
import com.example.RESTCRUD.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    // 게시글 작성 "api/post/create"
    @PostMapping("/create")
    public Long create(@Valid @RequestBody PostRequestDto postRequestDto) {
        return postService.create(postRequestDto);
    }

    // 게시글 수정 "api/posts/{pid}"
    @PutMapping("/{pid}")
    public Long update(@PathVariable Long pid, @Valid @RequestBody PostRequestDto postRequestDto) {
        postService.update(pid, postRequestDto.getTitle(), postRequestDto.getContent());

        return pid;
    }

    // 게시글 삭제 "api/posts/{pid}"
    @DeleteMapping("/{pid}")
    public Long delete(@PathVariable Long pid) {
        postService.delete(pid);

        return pid;
    }
}

