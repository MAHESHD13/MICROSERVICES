package com.pm.patientservice.mapper;

import java.time.LocalDate;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

public class PatientMapper {
	
	public static PatientResponseDTO toDTO(Patient patient) {
		PatientResponseDTO dto = new PatientResponseDTO();
		dto.setAddress(patient.getAddress());
		dto.setDateOfBirth(patient.getDateOfBirth().toString());
		dto.setEmail(patient.getEmail());
		dto.setId(patient.getId().toString());
		dto.setName(patient.getName());
		return dto;
	}
	public static Patient toEntity(PatientRequestDTO patientRequestDTO) {
		Patient entity = new Patient();
		entity.setAddress(patientRequestDTO.getAddress());
		entity.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
		entity.setEmail(patientRequestDTO.getEmail());
		entity.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
		entity.setName(patientRequestDTO.getName());
		return entity;
	}
}
