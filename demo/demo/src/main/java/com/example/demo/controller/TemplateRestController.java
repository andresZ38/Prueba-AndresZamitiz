package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.ApiResponse;
import com.example.demo.model.TemplateDetailDTO;
import com.example.demo.model.TemplateListDTO;
import com.example.demo.service.TemplateService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TemplateRestController {
	   @Autowired
	    private TemplateService templateService;
	  
	    @GetMapping("/templates")
	    public ResponseEntity<ApiResponse<List<TemplateListDTO>>> getTemplates() {
	        List<TemplateListDTO> templates = templateService.getAllTemplates();
	        
	        ApiResponse<List<TemplateListDTO>> response = ApiResponse.success(
	            templates,
	            "Templates by cycle and period"
	        );
	        
	        return ResponseEntity.ok(response);
	    }
	  
	    @GetMapping("/template/{id}")
	    public ResponseEntity<ApiResponse<TemplateDetailDTO>> getTemplateById(@PathVariable Integer id) {
	        TemplateDetailDTO template = templateService.getTemplateById(id);
	        
	        if (template == null) {
	            ApiResponse<TemplateDetailDTO> response = ApiResponse.error(
	                404,
	                "Template not found with id: " + id
	            );
	            return ResponseEntity.status(404).body(response);
	        }
	        
	        ApiResponse<TemplateDetailDTO> response = ApiResponse.success(
	            template,
	            "Templates by cycle and period"
	        );
	        
	        return ResponseEntity.ok(response);
	    }
}
