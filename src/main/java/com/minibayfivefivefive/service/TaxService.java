package com.minibayfivefivefive.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfivefivefive.domain.Tax;
import com.minibayfivefivefive.dto.TaxDTO;
import com.minibayfivefivefive.dto.TaxSearchDTO;
import com.minibayfivefivefive.dto.TaxPageDTO;
import com.minibayfivefivefive.dto.TaxConvertCriteriaDTO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TaxService extends GenericService<Tax, Integer> {

	List<Tax> findAll();

	ResultDTO addTax(TaxDTO taxDTO, RequestDTO requestDTO);

	ResultDTO updateTax(TaxDTO taxDTO, RequestDTO requestDTO);

    Page<Tax> getAllTaxs(Pageable pageable);

    Page<Tax> getAllTaxs(Specification<Tax> spec, Pageable pageable);

	ResponseEntity<TaxPageDTO> getTaxs(TaxSearchDTO taxSearchDTO);
	
	List<TaxDTO> convertTaxsToTaxDTOs(List<Tax> taxs, TaxConvertCriteriaDTO convertCriteria);

	TaxDTO getTaxDTOById(Integer taxId);



	
}
