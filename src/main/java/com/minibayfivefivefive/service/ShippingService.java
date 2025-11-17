package com.minibayfivefivefive.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfivefivefive.domain.Shipping;
import com.minibayfivefivefive.dto.ShippingDTO;
import com.minibayfivefivefive.dto.ShippingSearchDTO;
import com.minibayfivefivefive.dto.ShippingPageDTO;
import com.minibayfivefivefive.dto.ShippingConvertCriteriaDTO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ShippingService extends GenericService<Shipping, Integer> {

	List<Shipping> findAll();

	ResultDTO addShipping(ShippingDTO shippingDTO, RequestDTO requestDTO);

	ResultDTO updateShipping(ShippingDTO shippingDTO, RequestDTO requestDTO);

    Page<Shipping> getAllShippings(Pageable pageable);

    Page<Shipping> getAllShippings(Specification<Shipping> spec, Pageable pageable);

	ResponseEntity<ShippingPageDTO> getShippings(ShippingSearchDTO shippingSearchDTO);
	
	List<ShippingDTO> convertShippingsToShippingDTOs(List<Shipping> shippings, ShippingConvertCriteriaDTO convertCriteria);

	ShippingDTO getShippingDTOById(Integer shippingId);



	
}
