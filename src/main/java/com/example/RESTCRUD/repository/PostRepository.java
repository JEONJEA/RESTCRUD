package com.example.RESTCRUD.repository;

import com.example.RESTCRUD.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    //                                            Post 엔티티, PK 자료형 Long

    List<Post> findByMember_Mid(Long mid);
}
