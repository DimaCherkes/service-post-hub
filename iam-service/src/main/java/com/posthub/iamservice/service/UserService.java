package com.posthub.iamservice.service;

import com.posthub.iamservice.model.dto.user.UserDTO;
import com.posthub.iamservice.model.dto.user.UserSearchDTO;
import com.posthub.iamservice.model.request.user.NewUserRequest;
import com.posthub.iamservice.model.request.user.UpdateUserRequest;
import com.posthub.iamservice.model.request.user.UserSearchRequest;
import com.posthub.iamservice.model.response.PaginationResponse;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {

    UserDTO getById(@NotNull Integer userId);

    UserDTO createUser(@NotNull NewUserRequest request);

    UserDTO updateUser(@NotNull Integer userId, @NotNull UpdateUserRequest request);

    void softDeleteUser(Integer userId);

    PaginationResponse<UserSearchDTO> findAllUsers(Pageable pageable);

    PaginationResponse<UserSearchDTO> searchUsers(UserSearchRequest request, Pageable pageable);

}
