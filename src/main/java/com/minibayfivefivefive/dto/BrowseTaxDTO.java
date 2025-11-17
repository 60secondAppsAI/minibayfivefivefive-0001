package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseTaxDTO {

	private Integer ownerId;

	private Integer taxId;

	private Integer taxStatus;
	
	private Integer nextOrPrevious;
}

