package com.bajajgeneral.healthclaim.controller;

import com.bajajgeneral.healthclaim.dto.ClaimRequest;
import com.bajajgeneral.healthclaim.dto.ClaimResponse;
import com.bajajgeneral.healthclaim.service.ClaimService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claim")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    // GET all
    @GetMapping
    public List<ClaimResponse> getAll() {
        return service.getAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public ClaimResponse getClaim(@PathVariable Integer id) {
        return service.getById(id);
    }

    // GET by card number
    @GetMapping("/card/{idcardno}")
    public List<ClaimResponse> getByCardNo(@PathVariable String idcardno) {
        return service.getByIdCardNo(idcardno);
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ClaimResponse> create(@RequestBody ClaimRequest req) {
        return new ResponseEntity<>(service.createClaim(req), HttpStatus.CREATED);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ClaimResponse update(@PathVariable Integer id, @RequestBody ClaimRequest req) {
        return service.updateClaim(id, req);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        service.deleteClaim(id);
        return ResponseEntity.ok("Deleted");
    }
}
