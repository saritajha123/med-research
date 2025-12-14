package com.research.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.research.entity.MedResearchPrgm;


@Repository
public interface MedResearchPrgmRepo  extends JpaRepository<MedResearchPrgm,Long>{
	

}
