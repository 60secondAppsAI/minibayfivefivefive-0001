package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseShippingDTO {

	private Integer ownerId;

	private Integer shippingId;

	private Integer shippingStatus;
	
	private Integer nextOrPrevious;
}

