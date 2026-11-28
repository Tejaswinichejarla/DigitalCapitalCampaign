
package com.digitalcapital.campaign.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digitalcapital.campaign.entity.Campaign;
import com.digitalcapital.campaign.service.CampaignService;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService) {
        this.campaignService = campaignService;
    }

    // Create Campaign
    @PostMapping
    public ResponseEntity<Campaign> createCampaign(
            @Valid @RequestBody Campaign campaign) {

        Campaign savedCampaign =
                campaignService.createCampaign(campaign);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedCampaign);
    }

    // Get All Campaigns
    @GetMapping
    public ResponseEntity<List<Campaign>> getAllCampaigns() {

        return ResponseEntity.ok(
                campaignService.getAllCampaigns());
    }

    // Get Campaign By ID
    @GetMapping("/{id}")
    public ResponseEntity<Campaign> getCampaignById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                campaignService.getCampaignById(id));
    }

    // Update Campaign
    @PutMapping("/{id}")
    public ResponseEntity<Campaign> updateCampaign(
            @PathVariable Long id,
            @Valid @RequestBody Campaign campaign) {

        Campaign updatedCampaign =
                campaignService.updateCampaign(id, campaign);

        return ResponseEntity.ok(updatedCampaign);
    }

    // Delete Campaign
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCampaign(
            @PathVariable Long id) {

        campaignService.deleteCampaign(id);

        return ResponseEntity.noContent().build();
    }

    // Add Contribution Amount
    @PutMapping("/{id}/add-amount")
    public ResponseEntity<Campaign> addAmount(
            @PathVariable Long id,
            @RequestParam Double amount) {

        Campaign updatedCampaign =
                campaignService.addAmount(id, amount);

        return ResponseEntity.ok(updatedCampaign);
    }
}
