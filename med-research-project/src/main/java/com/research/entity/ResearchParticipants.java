package com.research.entity;

import java.time.LocalDate;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Entity
public class ResearchParticipants {
	@EmbeddedId
	ResearchParticipantsKey id;

	@ManyToOne
	@MapsId("participantsId")
	@JoinColumn(name = "participants_id")
	Participant participants;

	@ManyToOne
	@MapsId("medResearchPgmId")
	@JoinColumn(name = "med_research_prgm_id")
	MedResearchPrgm medresearchprgm;

	private LocalDate participantsStDate;
	private LocalDate participantsEndDate;

	public ResearchParticipantsKey getId() {
		return id;
	}

	public void setId(ResearchParticipantsKey id) {
		this.id = id;
	}

	public Participant getParticipants() {
		return participants;
	}

	public void setParticipants(Participant participants) {
		this.participants = participants;
	}

	public MedResearchPrgm getMedresearchprgm() {
		return medresearchprgm;
	}

	public void setMedresearchprgm(MedResearchPrgm medresearchprgm) {
		this.medresearchprgm = medresearchprgm;
	}

	public LocalDate getParticipantsStDate() {
		return participantsStDate;
	}

	public void setParticipantsStDate(LocalDate participantsStDate) {
		this.participantsStDate = participantsStDate;
	}

	public LocalDate getParticipantsEndDate() {
		return participantsEndDate;
	}

	public void setParticipantsEndDate(LocalDate participantsEndDate) {
		this.participantsEndDate = participantsEndDate;
	}

	public ResearchParticipants(ResearchParticipantsKey id, Participant participants, MedResearchPrgm medresearchprgm,
			LocalDate participantsStDate, LocalDate participantsEndDate) {
		super();
		this.id = id;
		this.participants = participants;
		this.medresearchprgm = medresearchprgm;
		this.participantsStDate = participantsStDate;
		this.participantsEndDate = participantsEndDate;
	}

	public ResearchParticipants() {
		super();
	}

	@Override
	public String toString() {
		return "ResearchParticipants [id=" + id + ", participants=" + participants + ", medresearchprgm="
				+ medresearchprgm + ", participantsStDate=" + participantsStDate + ", participantsEndDate="
				+ participantsEndDate + "]";
	}
	
	

}
