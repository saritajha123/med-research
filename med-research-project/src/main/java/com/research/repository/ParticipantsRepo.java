package com.research.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.research.entity.Participant;

@Repository
public interface ParticipantsRepo extends JpaRepository<Participant,Long>{
	
}