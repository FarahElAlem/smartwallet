package com.smartwallet.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartwallet.entity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long>{
	Optional<Wallet> findByUserId(Long userId);

}
