package com.minibayfivefivefive.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.minibayfivefivefive.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.minibayfivefivefive.domain.Profile;
import com.minibayfivefivefive.dto.ProfileDTO;
import com.minibayfivefivefive.dto.ProfileSearchDTO;
import com.minibayfivefivefive.dto.ProfilePageDTO;
import com.minibayfivefivefive.service.ProfileService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/profile")
@RestController
public class ProfileController {

	private final static Logger logger = LoggerFactory.getLogger(ProfileController.class);

	@Autowired
	ProfileService profileService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Profile> getAll() {

		List<Profile> profiles = profileService.findAll();
		
		return profiles;	
	}

	@GetMapping(value = "/{profileId}")
	@ResponseBody
	public ProfileDTO getProfile(@PathVariable Integer profileId) {
		
		return (profileService.getProfileDTOById(profileId));
	}

 	@RequestMapping(value = "/addProfile", method = RequestMethod.POST)
	public ResponseEntity<?> addProfile(@RequestBody ProfileDTO profileDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = profileService.addProfile(profileDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/profiles")
	public ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO) {
 
		return profileService.getProfiles(profileSearchDTO);
	}	

	@RequestMapping(value = "/updateProfile", method = RequestMethod.POST)
	public ResponseEntity<?> updateProfile(@RequestBody ProfileDTO profileDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = profileService.updateProfile(profileDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
