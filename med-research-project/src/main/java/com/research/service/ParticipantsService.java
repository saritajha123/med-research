package com.research.service;

import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.research.entity.Participant;
import com.research.repository.ParticipantsRepo;

import io.micrometer.common.util.StringUtils;

@Service
public class ParticipantsService {
	
	private static final Logger logger = LogManager.getLogger(ParticipantsService.class);
	
	@Autowired
	ParticipantsRepo pr;
	public List<Participant> GetAllParticipants(){
		return pr.findAll();
	}
	public Participant save(Participant participant) {
		
		logger.info("Saving participant with request: " + participant);
		
		return pr.save(participant);
	}
	public Participant findById(Long id) {
		return pr.findById(id).orElse(null);
	}
	public Participant updateParticipant(long id, Participant participantDetails) throws Exception {
		Participant participant = pr.findById(id).get();
		if (participant == null) {
			throw new Exception("Participant with this Id " + id + " not found.");
		}
			
		if(StringUtils.isNotBlank(participantDetails.getName())) {
			participant.setName(participantDetails.getName());
		}	
		
		if(StringUtils.isNotBlank(participantDetails.getGender())) {
		participant.setGender(participantDetails.getGender());
		}
		if(participantDetails.getAge()> 0 && participantDetails.getAge()<=150) {
		participant.setAge(participantDetails.getAge());
		}
		return pr.save(participant);
	}
	
	public Participant deleteParticipant(long id){
		
		Optional<Participant> p = pr.findById(id);
		
		p.map(participant -> {
        	pr.delete(participant);
        	return participant;
        });
		
		return p.orElse(null);
	}
	 

}
