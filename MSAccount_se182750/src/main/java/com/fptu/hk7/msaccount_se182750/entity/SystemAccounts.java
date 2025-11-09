package com.fptu.hk7.msaccount_se182750.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SystemAccounts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SystemAccounts {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountId;

    @Column(nullable = false, length = 100, unique = true)
    private String username;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    private Integer role;
    private Boolean isActive = true;
}

