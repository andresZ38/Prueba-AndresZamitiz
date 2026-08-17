package com.example.demo.model;

public class TemplateListDTO {
	private Integer id;
	private String name;
	private String fileName;
	private Integer students;

	public TemplateListDTO(Integer id, String name, String fileName, Integer students) {
		this.id = id;
		this.name = name;
		this.fileName = fileName;
		this.students = students;
	}

	public TemplateListDTO() {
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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public Integer getStudents() {
		return students;
	}

	public void setStudents(Integer students) {
		this.students = students;
	}
}
