package com.minibayfivefivefive.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfivefivefive.domain.Profile;
import com.minibayfivefivefive.dto.ProfileDTO;
import com.minibayfivefivefive.dto.ProfileSearchDTO;
import com.minibayfivefivefive.dto.ProfilePageDTO;
import com.minibayfivefivefive.dto.ProfileConvertCriteriaDTO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProfileService extends GenericService<Profile, Integer> {

	List<Profile> findAll();

	ResultDTO addProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

	ResultDTO updateProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

    Page<Profile> getAllProfiles(Pageable pageable);

    Page<Profile> getAllProfiles(Specification<Profile> spec, Pageable pageable);

	ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO);
	
	List<ProfileDTO> convertProfilesToProfileDTOs(List<Profile> profiles, ProfileConvertCriteriaDTO convertCriteria);

	ProfileDTO getProfileDTOById(Integer profileId);



	
}
