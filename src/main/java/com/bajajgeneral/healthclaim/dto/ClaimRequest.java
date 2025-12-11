package com.bajajgeneral.healthclaim.dto;

public class ClaimRequest {
    private String claimStatus;
    private String idCardNo;
    private String policyRef;
    private String memberName;

    public String getClaimStatus() { return claimStatus; }
    public void setClaimStatus(String claimStatus) { this.claimStatus = claimStatus; }

    public String getIdCardNo() { return idCardNo; }
    public void setIdCardNo(String idCardNo) { this.idCardNo = idCardNo; }

    public String getPolicyRef() { return policyRef; }
    public void setPolicyRef(String policyRef) { this.policyRef = policyRef; }

    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
}
