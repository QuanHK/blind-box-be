package com.fptu.hk7.msaccount_se182750.dto.response;

import com.fptu.hk7.msaccount_se182750.entity.SystemAccounts;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link SystemAccounts}
 */
@Value
public class SystemAccountsDto implements Serializable {
    Integer accountId;
    String username;
    String email;
    String password;
    Integer role;
    Boolean isActive;
}