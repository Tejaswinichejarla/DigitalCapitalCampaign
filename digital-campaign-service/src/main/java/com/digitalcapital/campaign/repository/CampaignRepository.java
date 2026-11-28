package com.digitalcapital.campaign.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digitalcapital.campaign.entity.Campaign;

public interface CampaignRepository extends JpaRepository<Campaign, Long> {

}