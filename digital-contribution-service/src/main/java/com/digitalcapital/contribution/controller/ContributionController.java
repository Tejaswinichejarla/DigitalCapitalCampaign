
package com.digitalcapital.contribution.controller;

import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.digitalcapital.contribution.entity.Contribution;
import com.digitalcapital.contribution.service.ContributionService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/contributions")
public class ContributionController {

    private final ContributionService contributionService;

    public ContributionController(
            ContributionService contributionService) {
        this.contributionService = contributionService;
    }

    // Create a new contribution
    @PostMapping
    public ResponseEntity<Contribution> createContribution(
            @Valid @RequestBody Contribution contribution,
            HttpServletRequest request) {

        String authorizationHeader =
                request.getHeader("Authorization");

        Contribution savedContribution =
                contributionService.createContribution(
                        contribution,
                        authorizationHeader
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedContribution);
    }

    // Get all contributions
    @GetMapping
    public ResponseEntity<List<Contribution>> getAllContributions() {

        return ResponseEntity.ok(
                contributionService.getAllContributions()
        );
    }

    // Get contribution by ID
    @GetMapping("/{id}")
    public ResponseEntity<Contribution> getContributionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                contributionService.getContributionById(id)
        );
    }

    // Get contributions by Campaign ID
    @GetMapping("/campaign/{campaignId}")
    public ResponseEntity<List<Contribution>> getContributionsByCampaign(
            @PathVariable Long campaignId) {

        return ResponseEntity.ok(
                contributionService.getContributionsByCampaign(campaignId)
        );
    }
}
