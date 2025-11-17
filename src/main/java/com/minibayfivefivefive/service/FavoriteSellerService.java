package com.minibayfivefivefive.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayfivefivefive.domain.FavoriteSeller;
import com.minibayfivefivefive.dto.FavoriteSellerDTO;
import com.minibayfivefivefive.dto.FavoriteSellerSearchDTO;
import com.minibayfivefivefive.dto.FavoriteSellerPageDTO;
import com.minibayfivefivefive.dto.FavoriteSellerConvertCriteriaDTO;
import com.minibayfivefivefive.service.GenericService;
import com.minibayfivefivefive.dto.common.RequestDTO;
import com.minibayfivefivefive.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FavoriteSellerService extends GenericService<FavoriteSeller, Integer> {

	List<FavoriteSeller> findAll();

	ResultDTO addFavoriteSeller(FavoriteSellerDTO favoriteSellerDTO, RequestDTO requestDTO);

	ResultDTO updateFavoriteSeller(FavoriteSellerDTO favoriteSellerDTO, RequestDTO requestDTO);

    Page<FavoriteSeller> getAllFavoriteSellers(Pageable pageable);

    Page<FavoriteSeller> getAllFavoriteSellers(Specification<FavoriteSeller> spec, Pageable pageable);

	ResponseEntity<FavoriteSellerPageDTO> getFavoriteSellers(FavoriteSellerSearchDTO favoriteSellerSearchDTO);
	
	List<FavoriteSellerDTO> convertFavoriteSellersToFavoriteSellerDTOs(List<FavoriteSeller> favoriteSellers, FavoriteSellerConvertCriteriaDTO convertCriteria);

	FavoriteSellerDTO getFavoriteSellerDTOById(Integer favoriteSellerId);



	
}
