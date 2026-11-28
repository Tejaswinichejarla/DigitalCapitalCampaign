package com.digitalcapital.campaign.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.digitalcapital.campaign.entity.Campaign;
import com.digitalcapital.campaign.repository.CampaignRepository;

@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {

    @Mock
    private CampaignRepository campaignRepository;

    @InjectMocks
    private CampaignService campaignService;

    @Test
    void testCreateCampaign() {

        Campaign campaign = new Campaign();
        campaign.setTitle("Education Fund");

        when(campaignRepository.save(any(Campaign.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Campaign result = campaignService.createCampaign(campaign);

        assertNotNull(result);
        assertEquals("Education Fund", result.getTitle());
        assertEquals(0.0, result.getCurrentAmount());

        verify(campaignRepository, times(1))
                .save(any(Campaign.class));
    }
}