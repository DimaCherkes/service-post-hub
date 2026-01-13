package com.posthub.iamservice.model.dto.user;

import com.posthub.iamservice.model.dto.role.RoleDTO;
import com.posthub.iamservice.model.enums.RegistrationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserSearchDTO implements Serializable {
    private String username;
    private String email;
    private LocalDateTime createdAt;
    private Boolean isDeleted;
    private RegistrationStatus registrationStatus;
    private List<RoleDTO> roles;
}