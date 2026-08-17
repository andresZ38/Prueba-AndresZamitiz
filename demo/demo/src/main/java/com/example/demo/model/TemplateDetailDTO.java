package com.example.demo.model;

import java.util.List;

public class TemplateDetailDTO {
	 private Integer id;
	    private String name;
	    private String fileName;
	    private List<Student> students;
	    private List<Field> fields;
	    
	    public TemplateDetailDTO() {
	    }
	    
	    public TemplateDetailDTO(Integer id, String name, String fileName, 
	                            List<Student> students, List<Field> fields) {
	        this.id = id;
	        this.name = name;
	        this.fileName = fileName;
	        this.students = students;
	        this.fields = fields;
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
	    
	    public List<Student> getStudents() {
	        return students;
	    }
	    
	    public void setStudents(List<Student> students) {
	        this.students = students;
	    }
	    
	    public List<Field> getFields() {
	        return fields;
	    }
	    
	    public void setFields(List<Field> fields) {
	        this.fields = fields;
	    }
}
