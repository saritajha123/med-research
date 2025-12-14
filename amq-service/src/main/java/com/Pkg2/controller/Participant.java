package com.Pkg2.controller;

public class Participant {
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
