package org.example.bankapp.repository;

import org.example.bankapp.model.Account;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository
        extends JpaRepository<Account, Long> {
}
