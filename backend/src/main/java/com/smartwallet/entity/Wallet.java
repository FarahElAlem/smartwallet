package com.smartwallet.entity;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.UpdateTimestamp;

import com.smartwallet.enums.WalletStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wallets")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Wallet {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal balance;
	
	@Column(nullable = false, length = 3)
	private String currency;
	
	@Column(nullable = false) @Enumerated(EnumType.STRING)
	private WalletStatus status;
	
	@Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	@UpdateTimestamp
	@Column(nullable = false)
	private Instant updatedAt;
	
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	private User user;
	
	public Wallet(User user) {
		this.user = user;
		this.status = WalletStatus.ACTIVE;
		this.balance = BigDecimal.ZERO;
		this.currency = "MAD";
		this.createdAt = Instant.now();
	}
	
	public boolean isActive() {
		return this.status == WalletStatus.ACTIVE;
	}
	
	public void freeze() {
		this.status = WalletStatus.FROZEN;
	}
	
	public void unfreeze() {
		this.status = WalletStatus.ACTIVE;
	}
	
	public boolean hasEnough(BigDecimal amount) {
		return this.balance.compareTo(amount) >= 0;
	}
	
	public void debit(BigDecimal amount) {
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Montant invalide");
		}
		else if(!this.isActive()) {
			throw new IllegalStateException("Portefeuille bloqué");			
		}
		else if (!this.hasEnough(amount)) {
			throw new IllegalStateException("Solde insuffisant");
		}
		else {
			this.balance = this.balance.subtract(amount);
		}
	}
	
	public void credit(BigDecimal amount) {
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Montant invalide");
		}
		else if(!this.isActive()) {
			throw new IllegalStateException("Portefeuille bloqué");			
		}
		else {
			this.balance = this.balance.add(amount);
		}
	}
	
}

