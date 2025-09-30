package com.applicationmodel.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.applicationmodel.domain.Quote;
import com.applicationmodel.dto.QuoteDTO;
import com.applicationmodel.dto.QuoteSearchDTO;
import com.applicationmodel.dto.QuotePageDTO;
import com.applicationmodel.dto.QuoteConvertCriteriaDTO;
import com.applicationmodel.service.GenericService;
import com.applicationmodel.dto.common.RequestDTO;
import com.applicationmodel.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface QuoteService extends GenericService<Quote, Integer> {

	List<Quote> findAll();

	ResultDTO addQuote(QuoteDTO quoteDTO, RequestDTO requestDTO);

	ResultDTO updateQuote(QuoteDTO quoteDTO, RequestDTO requestDTO);

    Page<Quote> getAllQuotes(Pageable pageable);

    Page<Quote> getAllQuotes(Specification<Quote> spec, Pageable pageable);

	ResponseEntity<QuotePageDTO> getQuotes(QuoteSearchDTO quoteSearchDTO);
	
	List<QuoteDTO> convertQuotesToQuoteDTOs(List<Quote> quotes, QuoteConvertCriteriaDTO convertCriteria);

	QuoteDTO getQuoteDTOById(Integer quoteId);







}





