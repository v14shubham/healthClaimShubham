package com.bajajgeneral.healthclaim.service;

import com.bajajgeneral.healthclaim.dto.ClaimRequest;
import com.bajajgeneral.healthclaim.dto.ClaimResponse;

import java.util.List;

public interface ClaimService {

    ClaimResponse getById(Integer id);

    List<ClaimResponse> getByIdCardNo(String idCardNo);

    ClaimResponse createClaim(ClaimRequest req);

    ClaimResponse updateClaim(Integer id, ClaimRequest req);

    void deleteClaim(Integer id);

    List<ClaimResponse> getAll();
}
