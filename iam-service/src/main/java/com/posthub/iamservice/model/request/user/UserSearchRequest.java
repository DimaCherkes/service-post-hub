package com.posthub.iamservice.model.request.user;

import com.posthub.iamservice.model.enums.RegistrationStatus;
import com.posthub.iamservice.model.enums.UserSortField;
import lombok.Data;

@Data
public class UserSearchRequest {

    private String username;
    private String email;
    private RegistrationStatus registrationStatus;

    private Boolean deleted;
    private String keyword;
    private UserSortField sortField;
}
