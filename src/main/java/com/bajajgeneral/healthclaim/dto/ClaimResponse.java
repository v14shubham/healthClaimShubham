package com.bajajgeneral.healthclaim.dto;

public class ClaimResponse {

    private Integer claimId;
    private String claimStatus;
    private String idCardNo;
    private String policyRef;
    private String memberName;

    public ClaimResponse(Integer claimId, String claimStatus, String idCardNo,
                         String policyRef, String memberName) {
        this.claimId = claimId;
        this.claimStatus = claimStatus;
        this.idCardNo = idCardNo;
        this.policyRef = policyRef;
        this.memberName = memberName;
    }

    public Integer getClaimId() { return claimId; }
    public String getClaimStatus() { return claimStatus; }
    public String getIdCardNo() { return idCardNo; }
    public String getPolicyRef() { return policyRef; }
    public String getMemberName() { return memberName; }
}
