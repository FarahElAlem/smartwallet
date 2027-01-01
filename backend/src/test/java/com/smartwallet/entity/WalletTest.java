package com.smartwallet.entity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.smartwallet.enums.Role;

public class WalletTest {
	
	@Test
	void debit_shouldDecreaseBalance() { 
	    User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet =  new Wallet(user);
		wallet.credit(BigDecimal.valueOf(1000));
		wallet.debit(BigDecimal.valueOf(900));
		assertThat(wallet.getBalance()).isEqualByComparingTo("100");
	}
	
	@Test
	void debit_shouldFail_whenBalanceInsufficient() {
		User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet = new Wallet(user);
	    wallet.credit(BigDecimal.valueOf(100));
	    assertThatThrownBy(() -> wallet.debit(new BigDecimal("1000")))
        .isInstanceOf(IllegalStateException.class);
	    assertThat(wallet.getBalance()).isEqualByComparingTo("100");
		
	}
	
	@Test
	void debit_shouldFail_whenAmountIsZero(){
		User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet = new Wallet(user);
	    assertThatThrownBy(() -> wallet.debit(new BigDecimal("0")))
        .isInstanceOf(IllegalArgumentException.class);
	}
	
	@Test
	void debit_shouldFail_whenWalletIsFrozen() {
		User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet = new Wallet(user);
		wallet.credit(BigDecimal.valueOf(2000));
		wallet.freeze();
		assertThatThrownBy(() -> wallet.debit(new BigDecimal("100")))
        .isInstanceOf(IllegalStateException.class);
		assertThat(wallet.getBalance()).isEqualByComparingTo("2000");

	}
	
	@Test
	void credit_shouldIncreaseBalance() {
		User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet = new Wallet(user);
		
		assertThat(wallet.getBalance()).isEqualByComparingTo("0");

		wallet.credit(BigDecimal.valueOf(2000));
		
		assertThat(wallet.getBalance()).isEqualByComparingTo("2000");
	}
	
	@Test
	void credit_shouldFail_whenAmountIsNegative() {
		User user = new User("Farah", "farah@example.com", "0600000000", "hash", Role.USER);
		Wallet wallet = new Wallet(user);
		wallet.credit(BigDecimal.valueOf(2000));
		assertThatThrownBy(() -> wallet.credit(new BigDecimal("-100")))
        .isInstanceOf(IllegalArgumentException.class);	
		assertThatThrownBy(() -> wallet.debit(new BigDecimal("-100")))
        .isInstanceOf(IllegalArgumentException.class);	
		assertThat(wallet.getBalance()).isEqualByComparingTo("2000");

	}
	
}
