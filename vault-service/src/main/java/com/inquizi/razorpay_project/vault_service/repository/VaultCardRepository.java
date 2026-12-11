package com.inquizi.razorpay_project.vault_service.repository;

import com.inquizi.razorpay_project.vault_service.entity.VaultCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VaultCardRepository extends JpaRepository<VaultCard, UUID> {
}
