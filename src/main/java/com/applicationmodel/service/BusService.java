package com.applicationmodel.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.applicationmodel.domain.Bus;
import com.applicationmodel.dto.BusDTO;
import com.applicationmodel.dto.BusSearchDTO;
import com.applicationmodel.dto.BusPageDTO;
import com.applicationmodel.dto.BusConvertCriteriaDTO;
import com.applicationmodel.service.GenericService;
import com.applicationmodel.dto.common.RequestDTO;
import com.applicationmodel.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BusService extends GenericService<Bus, Integer> {

	List<Bus> findAll();

	ResultDTO addBus(BusDTO busDTO, RequestDTO requestDTO);

	ResultDTO updateBus(BusDTO busDTO, RequestDTO requestDTO);

    Page<Bus> getAllBuss(Pageable pageable);

    Page<Bus> getAllBuss(Specification<Bus> spec, Pageable pageable);

	ResponseEntity<BusPageDTO> getBuss(BusSearchDTO busSearchDTO);
	
	List<BusDTO> convertBussToBusDTOs(List<Bus> buss, BusConvertCriteriaDTO convertCriteria);

	BusDTO getBusDTOById(Integer busId);







}





