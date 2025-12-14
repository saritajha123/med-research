package com.research.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ResearchParticipantsKey implements Serializable {
	@Column(name = "med_research_pgm_id")
	private Long medResearchPgmId;

	@Column(name = "participants_id")
	private Long participantsId;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public int hashCode() {
		return Objects.hash(medResearchPgmId, participantsId);
	}

	
	
	public ResearchParticipantsKey() {
		super();
	}



	public ResearchParticipantsKey(Long medResearchPgmId, Long participantsId) {
		super();
		this.medResearchPgmId = medResearchPgmId;
		this.participantsId = participantsId;
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ResearchParticipantsKey other = (ResearchParticipantsKey) obj;
		return Objects.equals(medResearchPgmId, other.medResearchPgmId)
				&& Objects.equals(participantsId, other.participantsId);
	}

	public Long getMedResearchPgmId() {
		return medResearchPgmId;
	}

	public void setMedResearchPgmId(Long medResearchPgmId) {
		this.medResearchPgmId = medResearchPgmId;
	}

	public Long getParticipantsId() {
		return participantsId;
	}

	public void setParticipantsId(Long participantsId) {
		this.participantsId = participantsId;
	}



	@Override
	public String toString() {
		return "ResearchParticipantsKey [medResearchPgmId=" + medResearchPgmId + ", participantsId=" + participantsId
				+ "]";
	}

    
	
}
