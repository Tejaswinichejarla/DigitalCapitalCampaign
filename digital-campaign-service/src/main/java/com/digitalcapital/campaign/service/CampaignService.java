
package com.digitalcapital.campaign.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.digitalcapital.campaign.entity.Campaign;
import com.digitalcapital.campaign.repository.CampaignRepository;

@Service
@Transactional
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository) {
        this.campaignRepository = campaignRepository;
    }

    public Campaign createCampaign(Campaign campaign) {
        campaign.setCurrentAmount(0.0);

        if (campaign.getStatus() == null) {
            campaign.setStatus("ACTIVE");
        }

        return campaignRepository.save(campaign);
    }

    @Transactional(readOnly = true)
    public List<Campaign> getAllCampaigns() {
        return campaignRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Campaign getCampaignById(Long id) {
        return campaignRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Campaign not found with ID: " + id));
    }

    public Campaign updateCampaign(Long id, Campaign updatedCampaign) {
        Campaign campaign = getCampaignById(id);

        campaign.setTitle(updatedCampaign.getTitle());
        campaign.setDescription(updatedCampaign.getDescription());
        campaign.setGoalAmount(updatedCampaign.getGoalAmount());
        campaign.setCreatorEmail(updatedCampaign.getCreatorEmail());
        campaign.setStatus(updatedCampaign.getStatus());

        return campaignRepository.save(campaign);
    }

    public void deleteCampaign(Long id) {
        Campaign campaign = getCampaignById(id);
        campaignRepository.delete(campaign);
    }
}
