package com.minibayfivefivefive.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseFavoriteSellerDTO {

	private Integer ownerId;

	private Integer favoriteSellerId;

	private Integer favoriteSellerStatus;
	
	private Integer nextOrPrevious;
}

