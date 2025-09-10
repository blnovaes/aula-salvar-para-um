/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.devsuperior.aula.dto;

import com.devsuperior.aula.entities.Department;

/**
 *
 * @author blnov
 */
public class DepartmentDTO {
     private Long id;
     private String name;


    public DepartmentDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
    
        public DepartmentDTO(Department entity) {
        id = entity.getId();
        name = entity.getName();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
     
     
}
