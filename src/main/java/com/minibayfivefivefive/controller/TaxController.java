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

import com.minibayfivefivefive.domain.Tax;
import com.minibayfivefivefive.dto.TaxDTO;
import com.minibayfivefivefive.dto.TaxSearchDTO;
import com.minibayfivefivefive.dto.TaxPageDTO;
import com.minibayfivefivefive.service.TaxService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/tax")
@RestController
public class TaxController {

	private final static Logger logger = LoggerFactory.getLogger(TaxController.class);

	@Autowired
	TaxService taxService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Tax> getAll() {

		List<Tax> taxs = taxService.findAll();
		
		return taxs;	
	}

	@GetMapping(value = "/{taxId}")
	@ResponseBody
	public TaxDTO getTax(@PathVariable Integer taxId) {
		
		return (taxService.getTaxDTOById(taxId));
	}

 	@RequestMapping(value = "/addTax", method = RequestMethod.POST)
	public ResponseEntity<?> addTax(@RequestBody TaxDTO taxDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = taxService.addTax(taxDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/taxs")
	public ResponseEntity<TaxPageDTO> getTaxs(TaxSearchDTO taxSearchDTO) {
 
		return taxService.getTaxs(taxSearchDTO);
	}	

	@RequestMapping(value = "/updateTax", method = RequestMethod.POST)
	public ResponseEntity<?> updateTax(@RequestBody TaxDTO taxDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = taxService.updateTax(taxDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
