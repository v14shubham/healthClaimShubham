package com.bajajgeneral.healthclaim.repository;

import com.bajajgeneral.healthclaim.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Integer> {
    List<Claim> findByIdCardNo(String idCardNo);
}
