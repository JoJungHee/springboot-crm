package com.sbproject.crm01.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.sbproject.crm01.entity.Car;
import com.sbproject.crm01.repository.CarRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CarService {
	
	private final CarRepository carRepository;

	// [1] 일반 사용자 기능
	
	// 전체 도서 목록 조회 -> 페이징 처리를 하지 않음
	public List<Car> getCarList() {
		return this.carRepository.findAll();
	}
	
	// 1. 전체 상품 목록 조회 -> 페이징 처리를 함
	// - pageNum: 현재 페이지 번호
	// - sortField: 정렬할 필드명
	// - sortWay: 정렬 방법 (오름차순 또는 내림차순)
	// 2. 차랑명, 제조회사, 차량구분 별로 조회 -> 페이징 처리를 함
	// - id를 기준으로 내림차순
	// 3. 검색을 통한 상품 조회 -> 페이징 처리를 함
	// - 차랑명, 제조회사, 차량구분의 3가지 조건을 가지고 조회
	
	public Page<Car> getCarList(int pageNum, String state, String keyword, int pageSize, String sortField, String sortWay) {
		Pageable pageable = PageRequest.of(pageNum-1, pageSize, 
					sortWay.equals("asc") ? Sort.by(sortField).ascending() : Sort.by(sortField).descending());
		
		switch(state) {
		case "company": 
			return carRepository.findByCompany(keyword, pageable);
		case "category": 
			return carRepository.findByCategory(keyword, pageable);
		case "fuelType": 
			return carRepository.findByFuelType(keyword, pageable);
		case "plant": 
			return carRepository.findByPlant(keyword, pageable);
		case "search": // search일 때 처리(검색)
			return carRepository.findByNameContainingOrCompanyContainingOrCategoryContainingOrderByNameAsc(keyword, keyword, keyword, pageable);
		default:       // all일 때 처리
			return carRepository.findAll(pageable);
		}
	}
	
	
	// 차량ID에 해당하는 차량 1건 조회
	public Car getCarByCarId(String carId) {
		return carRepository.findByCarId(carId);
	}
	
	// 메인보기 슬라이더에서 사용할 메서드
	/*
	public List<Car> getCarListSlider(String slider) {
		switch(slider) {
		case "main1":
			return this.carRepository.querySelectCategoryCount(3);
		case "main2":
			List<Car> b1 = this.carRepository.findTop5ByTitleContainingOrDescriptionContainingOrderByReleaseDateDesc("건강", "건강");
			List<Car> b2 = this.carRepository.findTop5ByTitleContainingOrDescriptionContainingOrderByReleaseDateDesc("요리", "요리");
			List<Car> b3 = this.carRepository.findTop5ByTitleContainingOrDescriptionContainingOrderByReleaseDateDesc("사랑", "사랑");
			List<Car> sliderList2 = new ArrayList<>();
			sliderList2.addAll(b1);
			sliderList2.addAll(b2);
			sliderList2.addAll(b3);
			return sliderList2;
		default: 
			return null;
		}
	}
	*/
	
	// 상세보기 슬라이더에서 사용할 메서드
	/*
	public List<Car> getCarListSlider2(String slider, Car car) {
		switch(slider) {
		case "detail1":
			List<Car> b1 = this.carRepository.findTop5ByAuthorOrderByReleaseDateDesc(book.getAuthor());
			List<Car> b2 = this.carRepository.findTop5ByCategoryOrderByReleaseDateDesc(book.getCategory());
			
			List<Car> b3 = new ArrayList<>();
			String word = book.getTitle();
			String[] words = word.split(" ");
			for(String w : words) {
				b3.addAll(this.carRepository.findTop5ByTitleContainingOrderByReleaseDateDesc(w));
			}
			List<Car> sliderList3 = new ArrayList<>();
			sliderList3.addAll(b1);
			sliderList3.addAll(b2);
			sliderList3.addAll(b3);
			return sliderList3;
		default:
			return null;
		}
	}	
	*/
		
		
		
		
		
	
	// ######################################################################################
	// [2] 관리자 기능
	
	// 차량 등록
	public void addNewCar(Car car) {
		carRepository.save(car);
	}
	
	// 전체 차량 목록 조회
	
	// 차량 1대 조회
	
	// 차량 정보 수정
	
	// 차량 삭제

}
