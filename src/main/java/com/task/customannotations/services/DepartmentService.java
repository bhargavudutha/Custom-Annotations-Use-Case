package com.task.customannotations.services;

import com.task.customannotations.dtos.DepartmentRequestDto;
import com.task.customannotations.dtos.DepartmentResponseDto;
import com.task.customannotations.entities.Department;
import com.task.customannotations.exceptions.ResourceNotFoundException;
import com.task.customannotations.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(department -> modelMapper.map(department, DepartmentResponseDto.class))
                .collect(Collectors.toList());
    }

    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        return modelMapper.map(department, DepartmentResponseDto.class);
    }

    public DepartmentResponseDto createDepartment(DepartmentRequestDto requestDto) {
        Department department = modelMapper.map(requestDto, Department.class);
        department.setId(null);
        department.setCreatedAt(LocalDateTime.now());

        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentResponseDto.class);
    }

    public DepartmentResponseDto updateDepartment(DepartmentRequestDto requestDto) {
        if (requestDto.getId() == null) {
            throw new IllegalArgumentException("Id is required for update");
        }

        Department existing = departmentRepository.findById(requestDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + requestDto.getId()));

        modelMapper.map(requestDto, existing);
        Department updated = departmentRepository.save(existing);

        return modelMapper.map(updated, DepartmentResponseDto.class);
    }

    public void deleteDepartment(Long id) {
        Department existing = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));

        departmentRepository.delete(existing);
    }
}