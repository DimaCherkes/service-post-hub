package com.posthub.iamservice.service;

import com.posthub.iamservice.model.dto.post.PostDTO;
import com.posthub.iamservice.model.dto.post.PostSearchDTO;
import com.posthub.iamservice.model.request.post.NewPostRequest;
import com.posthub.iamservice.model.request.post.PostSearchRequest;
import com.posthub.iamservice.model.request.post.UpdatePostRequest;
import com.posthub.iamservice.model.response.IamResponse;
import com.posthub.iamservice.model.response.PaginationResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Pageable;

public interface PostService {

    PostDTO getById(@NotNull Integer postId);

    PostDTO createPost(@NotNull NewPostRequest newPostRequest);

    PostDTO updatePost(@NotNull Integer postId, @NotNull UpdatePostRequest request);

    void softDeletePost(@NotNull Integer postId);

    IamResponse<PaginationResponse<PostSearchDTO>> findAllPosts(Pageable pageable);

    IamResponse<PaginationResponse<PostSearchDTO>> searchPosts(@NotNull PostSearchRequest request, Pageable pageable);

}
