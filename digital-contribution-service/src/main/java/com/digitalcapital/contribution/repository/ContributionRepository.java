package com.digitalcapital.contribution.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.digitalcapital.contribution.entity.Contribution;

public interface ContributionRepository extends JpaRepository<Contribution, Long> {
}