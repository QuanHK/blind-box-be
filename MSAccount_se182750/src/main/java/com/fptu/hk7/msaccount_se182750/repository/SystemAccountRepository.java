package com.fptu.hk7.msaccount_se182750.repository;

import com.fptu.hk7.msaccount_se182750.entity.SystemAccounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SystemAccountRepository extends JpaRepository<SystemAccounts, Integer> {
    Optional<SystemAccounts> findSystemAccountsByUsername(String username);
}
