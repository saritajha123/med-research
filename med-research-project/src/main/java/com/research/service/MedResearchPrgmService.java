package com.research.service;

import java.time.LocalDate;
import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.research.entity.MedResearchPrgm;
import com.research.entity.Participant;
import com.research.entity.ResearchParticipants;
import com.research.entity.ResearchParticipantsKey;
import com.research.repository.MedResearchPrgmRepo;
import com.research.repository.ParticipantsRepo;
import com.research.repository.ResearchParticipantsRepo;
import com.research.rest.MedResearchPrgmController;

import io.micrometer.common.util.StringUtils;

@Service
public class MedResearchPrgmService {
	
	private static final Logger logger = LogManager.getLogger(MedResearchPrgmService.class);

	@Autowired
	private MedResearchPrgmRepo mrpr;
	@Autowired
	private ParticipantsRepo pr;
	@Autowired
	private ResearchParticipantsRepo rpr;

	public List<MedResearchPrgm> GetAllMedResearchPrgm() {
		return mrpr.findAll();
	}

	public MedResearchPrgm save(MedResearchPrgm medResearchPrgm) {
		return mrpr.save(medResearchPrgm);
	}

	public MedResearchPrgm findById(Long id) {
		
		logger.info("Finding participant with id: " + id);
		
		return mrpr.findById(id).orElse(null);

	}

	public MedResearchPrgm updateMedResearchPrgm(long id, MedResearchPrgm medResearchPrgmDetails) throws Exception {
		mrpr.findById(id).map(medResearchPrgm -> {
			if(StringUtils.isNotBlank(medResearchPrgmDetails.getName())) {
				medResearchPrgm.setName(medResearchPrgmDetails.getName());
			}
			
			if(medResearchPrgmDetails.getStartDate() != null) {
				medResearchPrgm.setStartDate(medResearchPrgmDetails.getStartDate() );
			}
			
			if(medResearchPrgmDetails.getEndDate() != null) {
				medResearchPrgm.setEndDate(medResearchPrgmDetails.getEndDate() );
			}
			
			if(medResearchPrgmDetails.getImageData() != null) {
				medResearchPrgm.setImageData(medResearchPrgmDetails.getImageData() );
			}
			
			MedResearchPrgm updatedmedResearchPrgm = mrpr.save(medResearchPrgm);
			return updatedmedResearchPrgm;
		});
		return null;
	}

	public MedResearchPrgm deleteMedResearchPrgm(long id) {
		mrpr.findById(id).map(medResearchPrgm -> {
			mrpr.delete(medResearchPrgm);
			return medResearchPrgm;
		});

		return null;
	}

	public ResearchParticipants enrollParticipantInResearch(Long participantId, Long medResearchPrgmId,
			LocalDate partcStDt, LocalDate partcEndDt) throws Exception {
		Participant participant = pr.findById(participantId).orElse(null);
		MedResearchPrgm medResearchPrgm = mrpr.findById(medResearchPrgmId).orElse(null);

		if (participant == null || medResearchPrgm == null) {
			return null;
		}

		ResearchParticipantsKey key = new ResearchParticipantsKey(medResearchPrgmId, participantId);
		ResearchParticipants rp = new ResearchParticipants(key, participant, medResearchPrgm, partcStDt, partcEndDt);

		return rpr.save(rp);
	}

	public ResearchParticipants removeParticipantFromMedResearchPrgm(Long participantId, Long medResearchPrgmId)
			throws Exception {
		
		ResearchParticipantsKey key = new ResearchParticipantsKey(medResearchPrgmId, participantId);
		
		rpr.findById(key).map(researchParticipant -> {
			rpr.delete(researchParticipant);
			return researchParticipant;
		});
		
		return null;

	}

}