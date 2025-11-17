package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseItemDTO {

	private Integer ownerId;

	private Integer itemId;

	private Integer itemStatus;
	
	private Integer nextOrPrevious;
}

