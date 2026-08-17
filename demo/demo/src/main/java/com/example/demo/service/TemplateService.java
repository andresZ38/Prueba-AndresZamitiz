package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.model.Field;
import com.example.demo.model.Student;
import com.example.demo.model.Template;
import com.example.demo.model.TemplateDetailDTO;
import com.example.demo.model.TemplateListDTO;

@Service
public class TemplateService {
	 
    private List<Template> templates;
    
    public TemplateService() {
        initializeMockData();
    }

    public List<TemplateListDTO> getAllTemplates() {
        return templates.stream()
            .map(t -> new TemplateListDTO(
                t.getId(),
                t.getName(),
                t.getFileName(),
                t.getStudents() != null ? t.getStudents().size() : 0
            ))
            .collect(Collectors.toList());
    }
    
    public TemplateDetailDTO getTemplateById(Integer id) {
        Template template = templates.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElse(null);
        
        if (template == null) {
            return null;
        }
        
        return new TemplateDetailDTO(
            template.getId(),
            template.getName(),
            template.getFileName(),
            template.getStudents(),
            template.getFields()
        );
    }
    
    private void initializeMockData() {
        templates = new ArrayList<>();
        
        Template nestTemplate = new Template();
        nestTemplate.setId(146);
        nestTemplate.setName("Nest");
        nestTemplate.setFileName("nest.pdf");
        nestTemplate.setStudents(new ArrayList<>());
        nestTemplate.setFields(new ArrayList<>());
        
        templates.add(nestTemplate);
        
        List<Student> bloomStudents = new ArrayList<>();
        
        Student student1 = new Student();
        student1.setId(332);
        student1.setName("Fernando");
        student1.setLastName("Sandoval");
        student1.setSecondLastName("Flores");
        student1.setGroupId(423);
        student1.setGroupName("BLOOM");
        bloomStudents.add(student1);
        
        Student student2 = new Student();
        student2.setId(9037);
        student2.setName("Luis Felipe");
        student2.setLastName("Ramirez");
        student2.setSecondLastName(null);
        student2.setGroupId(423);
        student2.setGroupName("BLOOM");
        bloomStudents.add(student2);
        
        Student student3 = new Student();
        student3.setId(2323);
        student3.setName("Edgar");
        student3.setLastName("Moreno");
        student3.setSecondLastName(null);
        student3.setGroupId(423);
        student3.setGroupName("BLOOM");
        bloomStudents.add(student3);
        
        List<Field> bloomFields = new ArrayList<>();
        
        Field field1 = new Field();
        field1.setId(1);
        field1.setNombre("ART - ART - Art (Obs)");
        field1.setDescripcion("MO(x)Obs(y)T1");
        bloomFields.add(field1);
        
        Field field2 = new Field();
        field2.setId(2);
        field2.setNombre("ART - ART - Art (Obs)");
        field2.setDescripcion("MO(x)ObsT1");
        bloomFields.add(field2);
        
        Field field3 = new Field();
        field3.setId(3);
        field3.setNombre("ART - Art (Label Nombre Materia)");
        field3.setDescripcion("LblMO(x)SubjectName");
        bloomFields.add(field3);
        
        Field field4 = new Field();
        field4.setId(4);
        field4.setNombre("ART - Art (Titular)");
        field4.setDescripcion("MO(x)Titular");
        bloomFields.add(field4);
        
        Field field5 = new Field();
        field5.setId(5);
        field5.setNombre("ART - Art(Suplente)");
        field5.setDescripcion("MO(x)Suplente");
        bloomFields.add(field5);
        
        Template bloomTemplate = new Template();
        bloomTemplate.setId(147);
        bloomTemplate.setName("Bloom");
        bloomTemplate.setFileName("bloom.pdf");
        bloomTemplate.setStudents(bloomStudents);
        bloomTemplate.setFields(bloomFields);
        
        templates.add(bloomTemplate);

        Template hiveTemplate = new Template();
        hiveTemplate.setId(148);
        hiveTemplate.setName("Hive");
        hiveTemplate.setFileName("hive-2026.pdf");
        hiveTemplate.setStudents(new ArrayList<>());
        hiveTemplate.setFields(new ArrayList<>());
        
        templates.add(hiveTemplate);
    }
}
