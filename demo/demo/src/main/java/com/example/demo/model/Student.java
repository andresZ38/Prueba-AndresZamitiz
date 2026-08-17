package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Student {
	private Integer id;
	private String name;
	private String lastName;
	private String secondLastName;
	private Integer groupId;
	private String groupName;

	public Student() {
	}

	public Student(Integer id, String name, String lastName, String secondLastName, Integer groupId, String groupName) {
		this.id = id;
		this.name = name;
		this.lastName = lastName;
		this.secondLastName = secondLastName;
		this.groupId = groupId;
		this.groupName = groupName;
	}

	@JsonIgnore
	public String getFullName() {
		String fullName = name + " " + lastName;
		if (secondLastName != null && !secondLastName.isEmpty()) {
			fullName += " " + secondLastName;
		}
		return fullName;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSecondLastName() {
		return secondLastName;
	}

	public void setSecondLastName(String secondLastName) {
		this.secondLastName = secondLastName;
	}

	public Integer getGroupId() {
		return groupId;
	}

	public void setGroupId(Integer groupId) {
		this.groupId = groupId;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
}
