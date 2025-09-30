package com.applicationmodel.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.applicationmodel.domain.BusAssignment;
import com.applicationmodel.dto.BusAssignmentDTO;
import com.applicationmodel.dto.BusAssignmentSearchDTO;
import com.applicationmodel.dto.BusAssignmentPageDTO;
import com.applicationmodel.dto.BusAssignmentConvertCriteriaDTO;
import com.applicationmodel.service.GenericService;
import com.applicationmodel.dto.common.RequestDTO;
import com.applicationmodel.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BusAssignmentService extends GenericService<BusAssignment, Integer> {

	List<BusAssignment> findAll();

	ResultDTO addBusAssignment(BusAssignmentDTO busAssignmentDTO, RequestDTO requestDTO);

	ResultDTO updateBusAssignment(BusAssignmentDTO busAssignmentDTO, RequestDTO requestDTO);

    Page<BusAssignment> getAllBusAssignments(Pageable pageable);

    Page<BusAssignment> getAllBusAssignments(Specification<BusAssignment> spec, Pageable pageable);

	ResponseEntity<BusAssignmentPageDTO> getBusAssignments(BusAssignmentSearchDTO busAssignmentSearchDTO);
	
	List<BusAssignmentDTO> convertBusAssignmentsToBusAssignmentDTOs(List<BusAssignment> busAssignments, BusAssignmentConvertCriteriaDTO convertCriteria);

	BusAssignmentDTO getBusAssignmentDTOById(Integer busAssignmentId);







}





