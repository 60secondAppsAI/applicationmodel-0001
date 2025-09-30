package com.applicationmodel.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.applicationmodel.domain.DriverAssignment;
import com.applicationmodel.dto.DriverAssignmentDTO;
import com.applicationmodel.dto.DriverAssignmentSearchDTO;
import com.applicationmodel.dto.DriverAssignmentPageDTO;
import com.applicationmodel.dto.DriverAssignmentConvertCriteriaDTO;
import com.applicationmodel.service.GenericService;
import com.applicationmodel.dto.common.RequestDTO;
import com.applicationmodel.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DriverAssignmentService extends GenericService<DriverAssignment, Integer> {

	List<DriverAssignment> findAll();

	ResultDTO addDriverAssignment(DriverAssignmentDTO driverAssignmentDTO, RequestDTO requestDTO);

	ResultDTO updateDriverAssignment(DriverAssignmentDTO driverAssignmentDTO, RequestDTO requestDTO);

    Page<DriverAssignment> getAllDriverAssignments(Pageable pageable);

    Page<DriverAssignment> getAllDriverAssignments(Specification<DriverAssignment> spec, Pageable pageable);

	ResponseEntity<DriverAssignmentPageDTO> getDriverAssignments(DriverAssignmentSearchDTO driverAssignmentSearchDTO);
	
	List<DriverAssignmentDTO> convertDriverAssignmentsToDriverAssignmentDTOs(List<DriverAssignment> driverAssignments, DriverAssignmentConvertCriteriaDTO convertCriteria);

	DriverAssignmentDTO getDriverAssignmentDTOById(Integer driverAssignmentId);







}





