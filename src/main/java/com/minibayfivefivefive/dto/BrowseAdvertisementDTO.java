package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAdvertisementDTO {

	private Integer ownerId;

	private Integer advertisementId;

	private Integer advertisementStatus;
	
	private Integer nextOrPrevious;
}

