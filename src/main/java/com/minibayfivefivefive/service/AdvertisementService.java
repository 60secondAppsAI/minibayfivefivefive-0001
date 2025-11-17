package com.minibayfivefivefive.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfivefivefive.domain.Advertisement;
import com.minibayfivefivefive.dto.AdvertisementDTO;
import com.minibayfivefivefive.dto.AdvertisementSearchDTO;
import com.minibayfivefivefive.dto.AdvertisementPageDTO;
import com.minibayfivefivefive.dto.AdvertisementConvertCriteriaDTO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdvertisementService extends GenericService<Advertisement, Integer> {

	List<Advertisement> findAll();

	ResultDTO addAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO);

	ResultDTO updateAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO);

    Page<Advertisement> getAllAdvertisements(Pageable pageable);

    Page<Advertisement> getAllAdvertisements(Specification<Advertisement> spec, Pageable pageable);

	ResponseEntity<AdvertisementPageDTO> getAdvertisements(AdvertisementSearchDTO advertisementSearchDTO);
	
	List<AdvertisementDTO> convertAdvertisementsToAdvertisementDTOs(List<Advertisement> advertisements, AdvertisementConvertCriteriaDTO convertCriteria);

	AdvertisementDTO getAdvertisementDTOById(Integer advertisementId);



	
}
