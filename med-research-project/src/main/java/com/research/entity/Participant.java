package com.research.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table (name= "participants")
public class Participant {
	@Id	
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "participants_id")
	private Long participantsId;
	private String name;
	private int age;
	private String gender;

	public Long getparticipantsId() {
		return participantsId;
	}

	public void setparticipantsId(Long participantsId) {
		this.participantsId = participantsId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Participant [participantsId=" + participantsId + ", name=" + name + ", age=" + age + ", gender="
				+ gender + "]";
	}

	
	
}
