package com.applicationmodel.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.applicationmodel.domain.ApprovedBy;
import com.applicationmodel.dto.ApprovedByDTO;
import com.applicationmodel.dto.ApprovedBySearchDTO;
import com.applicationmodel.dto.ApprovedByPageDTO;
import com.applicationmodel.dto.ApprovedByConvertCriteriaDTO;
import com.applicationmodel.service.GenericService;
import com.applicationmodel.dto.common.RequestDTO;
import com.applicationmodel.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ApprovedByService extends GenericService<ApprovedBy, Integer> {

	List<ApprovedBy> findAll();

	ResultDTO addApprovedBy(ApprovedByDTO approvedByDTO, RequestDTO requestDTO);

	ResultDTO updateApprovedBy(ApprovedByDTO approvedByDTO, RequestDTO requestDTO);

    Page<ApprovedBy> getAllApprovedBys(Pageable pageable);

    Page<ApprovedBy> getAllApprovedBys(Specification<ApprovedBy> spec, Pageable pageable);

	ResponseEntity<ApprovedByPageDTO> getApprovedBys(ApprovedBySearchDTO approvedBySearchDTO);
	
	List<ApprovedByDTO> convertApprovedBysToApprovedByDTOs(List<ApprovedBy> approvedBys, ApprovedByConvertCriteriaDTO convertCriteria);

	ApprovedByDTO getApprovedByDTOById(Integer approvedById);







}





