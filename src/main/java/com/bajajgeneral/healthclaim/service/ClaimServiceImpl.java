package com.bajajgeneral.healthclaim.service;

import com.bajajgeneral.healthclaim.dto.ClaimRequest;
import com.bajajgeneral.healthclaim.dto.ClaimResponse;
import com.bajajgeneral.healthclaim.entity.Claim;
import com.bajajgeneral.healthclaim.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository repo;

    public ClaimServiceImpl(ClaimRepository repo) {
        this.repo = repo;
    }

    @Override
    public ClaimResponse getById(Integer id) {
        Claim c = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        return toResponse(c);
    }

    @Override
    public List<ClaimResponse> getByIdCardNo(String idCardNo) {
        return repo.findByIdCardNo(idCardNo)
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ClaimResponse createClaim(ClaimRequest req) {
        Claim c = new Claim();
        c.setClaimStatus(req.getClaimStatus());
        c.setIdCardNo(req.getIdCardNo());
        c.setPolicyRef(req.getPolicyRef());
        c.setMemberName(req.getMemberName());
        return toResponse(repo.save(c));
    }

    @Override
    public ClaimResponse updateClaim(Integer id, ClaimRequest req) {
        Claim c = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        c.setClaimStatus(req.getClaimStatus());
        c.setIdCardNo(req.getIdCardNo());
        c.setPolicyRef(req.getPolicyRef());
        c.setMemberName(req.getMemberName());
        return toResponse(repo.save(c));
    }

    @Override
    public void deleteClaim(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public List<ClaimResponse> getAll() {
        return repo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ClaimResponse toResponse(Claim c) {
        return new ClaimResponse(
                c.getClaimId(),
                c.getClaimStatus(),
                c.getIdCardNo(),
                c.getPolicyRef(),
                c.getMemberName()
        );
    }
}
