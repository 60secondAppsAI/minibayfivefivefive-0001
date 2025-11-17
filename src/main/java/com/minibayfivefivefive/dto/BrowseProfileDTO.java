package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseProfileDTO {

	private Integer ownerId;

	private Integer profileId;

	private Integer profileStatus;
	
	private Integer nextOrPrevious;
}

