package com.bajajgeneral.healthclaim.repository;

import com.bajajgeneral.healthclaim.model.BjazClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BjazClaimRepository extends JpaRepository<BjazClaim, Integer> {

}
