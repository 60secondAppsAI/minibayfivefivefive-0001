package com.minibayfivefivefive.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.minibayfivefivefive.dao.GenericDAO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.service.impl.GenericServiceImpl;
import com.minibayfivefivefive.dao.AdvertisementDAO;
import com.minibayfivefivefive.domain.Advertisement;
import com.minibayfivefivefive.dto.AdvertisementDTO;
import com.minibayfivefivefive.dto.AdvertisementSearchDTO;
import com.minibayfivefivefive.dto.AdvertisementPageDTO;
import com.minibayfivefivefive.dto.AdvertisementConvertCriteriaDTO;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import com.minibayfivefivefive.service.AdvertisementService;
import com.minibayfivefivefive.util.ControllerUtils;


@Service
public class AdvertisementServiceImpl extends GenericServiceImpl<Advertisement, Integer> implements AdvertisementService {

    private final static Logger logger = LoggerFactory.getLogger(AdvertisementServiceImpl.class);

	@Autowired
	AdvertisementDAO advertisementDao;

	

	@Override
	public GenericDAO<Advertisement, Integer> getDAO() {
		return (GenericDAO<Advertisement, Integer>) advertisementDao;
	}
	
	public List<Advertisement> findAll () {
		List<Advertisement> advertisements = advertisementDao.findAll();
		
		return advertisements;	
		
	}

	public ResultDTO addAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO) {

		Advertisement advertisement = new Advertisement();

		advertisement.setAdvertisementId(advertisementDTO.getAdvertisementId());

		advertisement.setAdDescription(advertisementDTO.getAdDescription());

		advertisement.setPostedDate(advertisementDTO.getPostedDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		advertisement = advertisementDao.save(advertisement);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Advertisement> getAllAdvertisements(Pageable pageable) {
		return advertisementDao.findAll(pageable);
	}

	public Page<Advertisement> getAllAdvertisements(Specification<Advertisement> spec, Pageable pageable) {
		return advertisementDao.findAll(spec, pageable);
	}

	public ResponseEntity<AdvertisementPageDTO> getAdvertisements(AdvertisementSearchDTO advertisementSearchDTO) {
	
			Integer advertisementId = advertisementSearchDTO.getAdvertisementId(); 
 			String adDescription = advertisementSearchDTO.getAdDescription(); 
 			Date postedDate = advertisementSearchDTO.getPostedDate();
 			String sortBy = advertisementSearchDTO.getSortBy();
			String sortOrder = advertisementSearchDTO.getSortOrder();
			String searchQuery = advertisementSearchDTO.getSearchQuery();
			Integer page = advertisementSearchDTO.getPage();
			Integer size = advertisementSearchDTO.getSize();

	        Specification<Advertisement> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, advertisementId, "advertisementId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, adDescription, "adDescription"); 
			
			spec = ControllerUtils.andIfNecessary(spec, postedDate, "postedDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("adDescription")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Advertisement> advertisements = this.getAllAdvertisements(spec, pageable);
		
		//System.out.println(String.valueOf(advertisements.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(advertisements.getTotalPages()));
		
		List<Advertisement> advertisementsList = advertisements.getContent();
		
		AdvertisementConvertCriteriaDTO convertCriteria = new AdvertisementConvertCriteriaDTO();
		List<AdvertisementDTO> advertisementDTOs = this.convertAdvertisementsToAdvertisementDTOs(advertisementsList,convertCriteria);
		
		AdvertisementPageDTO advertisementPageDTO = new AdvertisementPageDTO();
		advertisementPageDTO.setAdvertisements(advertisementDTOs);
		advertisementPageDTO.setTotalElements(advertisements.getTotalElements());
		return ResponseEntity.ok(advertisementPageDTO);
	}

	public List<AdvertisementDTO> convertAdvertisementsToAdvertisementDTOs(List<Advertisement> advertisements, AdvertisementConvertCriteriaDTO convertCriteria) {
		
		List<AdvertisementDTO> advertisementDTOs = new ArrayList<AdvertisementDTO>();
		
		for (Advertisement advertisement : advertisements) {
			advertisementDTOs.add(convertAdvertisementToAdvertisementDTO(advertisement,convertCriteria));
		}
		
		return advertisementDTOs;

	}
	
	public AdvertisementDTO convertAdvertisementToAdvertisementDTO(Advertisement advertisement, AdvertisementConvertCriteriaDTO convertCriteria) {
		
		AdvertisementDTO advertisementDTO = new AdvertisementDTO();

		advertisementDTO.setAdvertisementId(advertisement.getAdvertisementId());

		advertisementDTO.setAdDescription(advertisement.getAdDescription());

		advertisementDTO.setPostedDate(advertisement.getPostedDate());
		
		return advertisementDTO;
	}

	public ResultDTO updateAdvertisement(AdvertisementDTO advertisementDTO, RequestDTO requestDTO) {
		
		Advertisement advertisement = advertisementDao.getById(advertisementDTO.getAdvertisementId());
		
		advertisement.setAdvertisementId(ControllerUtils.setValue(advertisement.getAdvertisementId(), advertisementDTO.getAdvertisementId()));
		
		advertisement.setAdDescription(ControllerUtils.setValue(advertisement.getAdDescription(), advertisementDTO.getAdDescription()));
		
		advertisement.setPostedDate(ControllerUtils.setValue(advertisement.getPostedDate(), advertisementDTO.getPostedDate()));

        advertisement = advertisementDao.save(advertisement);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AdvertisementDTO getAdvertisementDTOById(Integer advertisementId) {
	
		Advertisement advertisement = advertisementDao.getById(advertisementId);
		
		AdvertisementConvertCriteriaDTO convertCriteria = new AdvertisementConvertCriteriaDTO();
		return(this.convertAdvertisementToAdvertisementDTO(advertisement,convertCriteria));
	}

}
