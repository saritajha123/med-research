package com.research.rest;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.research.entity.Participant;
import com.research.service.ParticipantsService;

@RestController
@RequestMapping("/api")
public class ParticipantsController {

	private static final Logger logger = LogManager.getLogger(ParticipantsController.class);

	@Autowired
	ParticipantsService ps;
	
	@Autowired
	@Qualifier("amqSenderChannel")
	private MessageChannel amqChannel;

	@GetMapping("/participant/all")
	public ResponseEntity<List<Participant>> GetAllParticipants() {
		logger.info("Fetching all participants. ");
		return new ResponseEntity<>(ps.GetAllParticipants(), HttpStatus.OK);
	}

	@PostMapping("/participant")
	public Participant createParticipant(@RequestBody Participant participants) {
		logger.info("Creating participant for request: " + participants);
		return ps.save(participants);
	}

	@GetMapping("/participant/{id}")
	public Participant getParticipantById(@PathVariable Long id) {
		logger.info("Fetching participant with id: " + id);
		return ps.findById(id);
	}

	@PutMapping("/participant/{id}")
	public Participant updateParticipant(@PathVariable Long id, @RequestBody Participant participantDetails)
			throws Exception {
		logger.info("Updating participant with id: " + id);
		return ps.updateParticipant(id, participantDetails);
	}

	@DeleteMapping("/participant/{id}")
	public ResponseEntity<Participant> deleteParticipant(@PathVariable Long id) {
		
		logger.info("Deleting participant with id: " + id);
		
		Participant p = ps.deleteParticipant(id);
		
		if (p != null) {
			Message<Participant> message = MessageBuilder.withPayload(p).build();
			amqChannel.send(message);
			return ResponseEntity.ok(p);
		} else {
			return null;
		}

	}

}
