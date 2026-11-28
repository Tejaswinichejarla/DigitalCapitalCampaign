
package com.digitalcapital.contribution.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import com.digitalcapital.contribution.entity.Contribution;
import com.digitalcapital.contribution.repository.ContributionRepository;

@Service
public class ContributionService {

    private final ContributionRepository contributionRepository;

    private final RestClient campaignRestClient;
    private final RestClient paymentRestClient;

    public ContributionService(
            ContributionRepository contributionRepository,
            @Qualifier("loadBalancedRestClientBuilder")
            RestClient.Builder restClientBuilder) {

        this.contributionRepository = contributionRepository;

        // Connection to Campaign Service through Eureka
        this.campaignRestClient = restClientBuilder
                .baseUrl("http://digital-campaign-service")
                .build();

        // Connection to Payment Service through Eureka
        this.paymentRestClient = restClientBuilder
                .baseUrl("http://digital-payment-service")
                .build();
    }

    // Create a new contribution
    @Transactional
    public Contribution createContribution(
            Contribution contribution,
            String authorizationHeader) {

        // 1. Initially mark contribution as PENDING
        contribution.setStatus("PENDING");

        // 2. Save contribution
        Contribution savedContribution =
                contributionRepository.save(contribution);

        try {

            // 3. Update Campaign Service
            campaignRestClient.put()
                    .uri(uriBuilder -> uriBuilder
                            .path("/api/campaigns/{id}/add-amount")
                            .queryParam("amount", savedContribution.getAmount())
                            .build(savedContribution.getCampaignId()))
                    .header("Authorization", authorizationHeader)
                    .retrieve()
                    .toBodilessEntity();

            // 4. Send payment information to Payment Service
            paymentRestClient.post()
                    .uri("/api/payments")
                    .header("Authorization", authorizationHeader)
                    .body(Map.of(
                            "contributionId", savedContribution.getId(),
                            "campaignId", savedContribution.getCampaignId(),
                            "contributorEmail",
                            savedContribution.getContributorEmail(),
                            "amount", savedContribution.getAmount(),
                            "paymentMethod", "UPI"
                    ))
                    .retrieve()
                    .toBodilessEntity();

            // 5. Mark contribution as SUCCESS
            savedContribution.setStatus("SUCCESS");

            return contributionRepository.save(savedContribution);

        } catch (Exception e) {

            // 6. Mark contribution as FAILED
            savedContribution.setStatus("FAILED");

            contributionRepository.save(savedContribution);

            throw new RuntimeException(
                    "Contribution processing failed: "
                            + e.getMessage(), e);
        }
    }

    // Get all contributions
    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    // Get contribution by ID
    public Contribution getContributionById(Long id) {
        return contributionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Contribution not found"));
    }

    // Get contributions by Campaign ID
    public List<Contribution> getContributionsByCampaign(Long campaignId) {
        return contributionRepository.findAll()
                .stream()
                .filter(c -> c.getCampaignId().equals(campaignId))
                .toList();
    }
}
