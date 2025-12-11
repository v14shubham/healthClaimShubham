package com.bajajgeneral.healthclaim.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bjaz_hm_clm_register")
public class BjazClaim {

    @Id
    @Column(name = "claim_id")
    private Integer claimId;

    @Column(name = "claim_status")
    private String claimStatus;

    public BjazClaim() {}

    public Integer getClaimId() { return claimId; }
    public void setClaimId(Integer claimId) { this.claimId = claimId; }

    public String getClaimStatus() { return claimStatus; }
    public void setClaimStatus(String claimStatus) { this.claimStatus = claimStatus; }
}
