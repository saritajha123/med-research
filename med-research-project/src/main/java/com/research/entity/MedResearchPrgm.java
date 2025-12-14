package com.research.entity;

import java.time.LocalDate;
import java.util.Arrays;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "med_research_prgm")
public class MedResearchPrgm {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "med_research_prgm_id")
	private Long medPesearchPrgmId;
	private String name;
	private LocalDate startDate;
	private LocalDate endDate;
	
	@JsonIgnore
	@Lob
	@Column(name = "reacher_doc", length = 1000)
	private byte[] imageData;

	public Long getmedPesearchPrgmId() {
		return medPesearchPrgmId;
	}

	public void setmedPesearchPrgmId(Long medPesearchPrgmId) {
		this.medPesearchPrgmId = medPesearchPrgmId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public Object map(Object object) {
		return null;
	}

	public byte[] getImageData() {
		return imageData;
	}

	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}

	@Override
	public String toString() {
		return "MedResearchPrgm [medPesearchPrgmId=" + medPesearchPrgmId + ", name=" + name + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", imageData=" + Arrays.toString(imageData) + "]";
	}
	

}
