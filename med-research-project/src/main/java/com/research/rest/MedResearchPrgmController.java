package com.research.rest;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.research.entity.MedResearchPrgm;
import com.research.entity.ResearchParticipants;
import com.research.service.MedResearchPrgmService;

import io.micrometer.common.util.StringUtils;

@RestController
@RequestMapping("/research")
public class MedResearchPrgmController {
	
	private static final Logger logger = LogManager.getLogger(MedResearchPrgmController.class);
	
	@Autowired
	MedResearchPrgmService mrps;
	
	@Autowired
	ObjectMapper objMapper;

	@PostMapping(value = "/medResearchPrgm", consumes = "multipart/form-data")
	public MedResearchPrgm createCourse(@RequestPart("file") MultipartFile file, @RequestPart("data") String data) {
		
		if(file == null && StringUtils.isBlank(data)) {
			return null;
		}
		
		logger.info("Creating new medResearchPrgm for request " + data);
		
		MedResearchPrgm medResearchPrgm;
		try {
			medResearchPrgm = objMapper.readValue(data, MedResearchPrgm.class);
			medResearchPrgm.setImageData(file.getBytes());
		} catch (Exception e) {
			System.out.println("Error processing request: " + e.getMessage());
			return null;
		}
		
		return mrps.save(medResearchPrgm);
	}
	
	@PutMapping(value = "/medResearchPrgm/{id}", consumes = "multipart/form-data")
	public MedResearchPrgm updateMedResearchPrgm(@PathVariable long id, @RequestPart("file") MultipartFile file, @RequestPart("data") String data) throws Exception {
		
		if(file == null && StringUtils.isBlank(data)) {
			return null;
		}
		
		logger.info("Updating medResearchPrgm with id: " + id);
		MedResearchPrgm medResearchPrgm = null;
		
		if(StringUtils.isNotEmpty(data)) {
			medResearchPrgm = objMapper.readValue(data, MedResearchPrgm.class);
		}else {
			medResearchPrgm = new MedResearchPrgm();
		}
		
		if(file != null) {
			medResearchPrgm.setImageData(file.getBytes());
		}
		
		return mrps.updateMedResearchPrgm(id, medResearchPrgm);
	}

	@GetMapping("/medResearchPrgm/all")
	public List<MedResearchPrgm> GetAllMedResearchPrgm() {
		
		logger.info("Fetching all medResearchPrgm");
		
		return mrps.GetAllMedResearchPrgm();
	}

	@GetMapping("/medResearchPrgm/{id}")
	public ResponseEntity<List<MedResearchPrgm>> GetAllParticipants() {
		logger.info("Fetching all medResearchPrgm.");
		return new ResponseEntity<>(mrps.GetAllMedResearchPrgm(), HttpStatus.OK);
	}


	@DeleteMapping("/medResearchPrgm/{id}")
	public ResponseEntity<MedResearchPrgm> deletemedResearchPrgm(@PathVariable Long id) {
		MedResearchPrgm mr = mrps.deleteMedResearchPrgm(id);

		logger.info("Deleting medResearchPrgm with id: " + id);
		
		if (mr != null) {
			return ResponseEntity.ok(mr);
		} else {
			return null;

		}
	}

	@PostMapping("/medResearchPrgm/participant")
	public ResponseEntity<?> enrollParticipantInResearch(@RequestBody ResearchParticipants rp) throws Exception {
		
		if(rp == null || rp.getId() == null) {
			return null;
		}
		
		logger.info("Adding participant with id: " + rp.getId().getParticipantsId() + " from med research project with id: " + rp.getId().getMedResearchPgmId());
		
		mrps.enrollParticipantInResearch(rp.getId().getParticipantsId(), rp.getId().getMedResearchPgmId(),
				rp.getParticipantsStDate(), rp.getParticipantsEndDate());
		return ResponseEntity.ok().build();
	}

	@DeleteMapping("/participant/{participantId}/medResearchPrgm/{medResearchPrgmId}")
	public ResponseEntity<?> removeParticipantFromMedResearchPrgm(@PathVariable long participantId,
			@PathVariable long medResearchPrgmId) throws Exception {

		logger.info("Deleting participant with id: " + participantId + " from med research project with id: " + medResearchPrgmId);
		
		ResearchParticipants rp = mrps.removeParticipantFromMedResearchPrgm(participantId, medResearchPrgmId);
		
		if (rp != null) {
			return ResponseEntity.ok(rp);
		} else {
			return null;

		}
	}

}
