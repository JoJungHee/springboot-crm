package com.sbproject.crm01.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sbproject.crm01.entity.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {				
	
	// 차량ID를 통한 상세보기 (1건)
	Car findByCarId(String carId);
	
	// 전체 차량 목록 조회 -> 페이징 처리
	Page<Car> findAll(Pageable pageable);
	
	// 필드별로 차량 목록을 조회하는 메서드 -> 페이징 처리를 함
	// - 제조회사별 차량 목록
	Page<Car> findByCompany(String keyword, Pageable pageable);
		
	// - 차량구분별 차량 목록
	Page<Car> findByCategory(String keyword, Pageable pageable);
	
	// - 연료타입별 차량 목록
	Page<Car> findByFuelType(String keyword, Pageable pageable);
	
	// - 해외공장별 차량 목록
	Page<Car> findByPlant(String keyword, Pageable pageable);
	
	// - 검색을 통한 상품 목록 조회 : 차량명, 제조회사, 차량구분의 3가지 필드를 조회, 차량명에 대한 오름차순
	Page<Car> findByNameContainingOrCompanyContainingOrCategoryContainingOrderByNameAsc(String keyword1, String keyword2, String keyword3, Pageable pageable);
	
	// 메인 상단 슬라이더 1 - 최신 상품 (category별로 최신상품 3개씩) 
	// - books.html 사용
	/*
	public final String SELECT_CATEGORY_COUNT = 
		"select * from (select *, row_number() over (partition by category order by release_date desc) as rn from book) as ranking "
		+ "where ranking.rn <= :count";
	@Query(value = SELECT_CATEGORY_COUNT, nativeQuery = true)
	List<Car> querySelectCategoryCount(@Param("count") int count);
	*/
	
	// 메인 하단 슬라이드 2 - 추천 상품 (건강, 요리, 사랑 키워드 별로 제목 또는 내용에서 조회해서 5건씩)
	// - books.html 사용
	/*
	public List<Car> findTop5ByTitleContainingOrDescriptionContainingOrderByReleaseDateDesc(String keyword1, String keyword2);
	*/
	
	// 상세 하단 슬라이드 1 - (제목, 저자, 상품분류 별로 5개씩 관련 상품)
	// - 제목은 파싱해서 조회, 저자와 상품분류는 그대로 조회
	// - 중복 데이터 제거 필요
	/*
	public List<Car> findTop5ByAuthorOrderByReleaseDateDesc(String author);
	public List<Car> findTop5ByCategoryOrderByReleaseDateDesc(String category);
	public List<Car> findTop5ByTitleContainingOrderByReleaseDateDesc(String category);
	*/
}
