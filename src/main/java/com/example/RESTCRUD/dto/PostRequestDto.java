package com.example.RESTCRUD.dto;

import com.example.RESTCRUD.domain.Post;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PostRequestDto {
    private String title;
    private String content;
    private Long memberId;

}
