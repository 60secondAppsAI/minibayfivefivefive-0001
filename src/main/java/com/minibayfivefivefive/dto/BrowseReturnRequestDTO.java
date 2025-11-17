package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReturnRequestDTO {

	private Integer ownerId;

	private Integer returnRequestId;

	private Integer returnRequestStatus;
	
	private Integer nextOrPrevious;
}

