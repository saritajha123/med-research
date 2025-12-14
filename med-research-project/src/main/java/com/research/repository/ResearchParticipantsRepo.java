package com.research.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.research.entity.ResearchParticipants;
import com.research.entity.ResearchParticipantsKey;

public interface ResearchParticipantsRepo extends JpaRepository<ResearchParticipants,ResearchParticipantsKey> {



}
