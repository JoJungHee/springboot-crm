package com.sbproject.crm01.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.sbproject.crm01.entity.Car;
import com.sbproject.crm01.service.CarService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

@Log
@RequiredArgsConstructor
@Controller
@RequestMapping("/cars")
public class CarController {

	private final CarService carService;
	
	// 페이징 설정
	private int pageSize = 6; // 페이지당 상품 개수 (3개씩 2줄)
	private int pageBlock = 5; // 페이지 블럭수 (보여지는 페이지 블럭이 5개씩)
	
	// [1] 일반 사용자 기능	

	
	// 상품 전체 목록 조회 -> 페이징 처리된 메서드로 이동
	@GetMapping
	public String requestCarList(Model model) {
		return requestCarListPaging(1, "all", null, model);
	}
	
	// 제조회사, 차량구분 별로 상품 조회 -> 페이징 처리된 메서드로 이동
	// - id를 기준으로 내림차순
	@GetMapping("/state")
	public String requestCarListByState(
			@RequestParam(name = "pageNum", defaultValue = "1") int pageNum,
			@RequestParam(name = "state", defaultValue = "all") String state,
			@RequestParam(name = "keyword") String keyword,
			Model model) {
		return requestCarListPaging(pageNum, state, keyword, model);
	}
	
	// 검색을 통한 상품 조회 -> 페이징 처리된 메서드로 이동
	// 차량명, 제조회사, 차량구분 3가지 필드에 대한 검색 -> 차량명에 대한 오름차순
	@PostMapping("/search")
	public String requestCarListBySearch(
			@RequestParam(name = "pageNum", defaultValue = "1") int pageNum,
			@RequestParam(name = "state", defaultValue = "search") String state,
			@RequestParam(name = "keyword") String keyword,
			Model model) {
		return requestCarListPaging(pageNum, state, keyword, model);
	}
		
	// 상품 전체 목록 조회 -> 페이징 처리를 함
	// defaultValue: 해당 매개변수의 값이 없을 때 사용하는 값
	@GetMapping("/paging")
	public String requestCarListPaging(
			@RequestParam(name = "pageNum", defaultValue = "1") int pageNum,
			@RequestParam(name = "state", defaultValue = "all") String state,
			@RequestParam(name = "keyword") String keyword,
			Model model) {
		// 출판일을 기준으로 최근 순으로 보여줌 
		Page<Car> paging = carService.getCarList(pageNum, state, keyword, pageSize, "id", "desc");
		
		// 페이징 처리된 도서 목록 획득
		List<Car> carList = paging.getContent();
		
		// 페이지블럭의 시작번호, 끝번호 설정
		int startPage = pageNum - (pageNum - 1) % pageBlock;
		int endPage = startPage + pageBlock - 1;
		
		// 페이징 정보를 모델에 저장
		model.addAttribute("carList", carList);                    // 차량 목록
		model.addAttribute("pageNum", pageNum);                      // 현재 페이지 번호
		model.addAttribute("pageBlock", pageBlock);                  // 페이지블럭수, ex) 5 
		model.addAttribute("totalItems", paging.getTotalElements()); // 전체 건수, ex) 165건
		model.addAttribute("totalPages", paging.getTotalPages());    // 전체 페이지수, ex) 165건 / 12씩 = 13.75 -> 14개 페이지
		model.addAttribute("startPage", startPage);                  // 블럭의 시작페이지
		model.addAttribute("endPage", endPage);                      // 블럭의 끝페이지
		model.addAttribute("state", state);                          // all, author, publisher, category, bookCondition 중의 1개의 값
		model.addAttribute("keyword", keyword);                      // state에서 사용할 값
		
		// 하단 슬라이더 - 추천 상품 (건강, 요리, 사랑 키워드 별로 제목 또는 내용에서 조회해서 5건씩)
		//List<Car> sliderList2 = this.carService.getBookListSlider("main2");
		//model.addAttribute("sliderList2", sliderList2);
		//sliderList2.forEach(c -> log.info(c.toString()));
		
		return "car/cars";
	}
	
	// 도서 상세 보기 (1권)
	// 1번 방법 - PathVariable 사용
	@GetMapping("/car/{carId}")
	public String requestCarByCarId(@PathVariable("carId") String carId, Model model) {
		Car car = this.carService.getCarByCarId(carId);
		model.addAttribute("car", car);
		
		// 하단 슬라이더 - 관련 상품 (제목, 저자, 상품분류 별로 5개씩 관련 상품)
		/*
		List<Car> sliderList3 = this.carService.getBookListSlider2("detail1", book);
		model.addAttribute("sliderList3", sliderList3);
		*/
		return "car/car";
	}
	
	// 2번 방법 - RequestParam 사용
	/*
	@GetMapping("/car")
	public String requestBookById(@RequestParam("carkId") String carId, Model model) {
		Car car = this.carService.getCarByCarId(carId);
		return "car/car";
	}
	*/
	
	// 파일이미지 다운로드
	@GetMapping("/download")
	public void downloadBookImage(@RequestParam("file") String file, 
			HttpServletResponse response) throws IOException {
		File imageFile = new File(fileDir + file);
		response.setContentType("application/download");
		response.setContentLength((int)imageFile.length());
		response.setHeader("Content-disposition", "attachment;filename=\"" + file + "\"");
		
		OutputStream os = response.getOutputStream();
		FileInputStream fis = new FileInputStream(imageFile);
		FileCopyUtils.copy(fis, os);
		
		fis.close();
		os.close();
	}
	
	// 도서ID에 해당하는 도서 1건 조회
	
	// ################################################################################
	// [2] 관리자 기능
	
	// 도서 등록
	// 도서 등록 폼
	@GetMapping("/admin/add")
	public String requestAddCarForm(Model model) {
		model.addAttribute("car", new Car());
		return "car/addCar";
	}
	
	private String fileDir = "c:/upload02/";
	
	// 도서 등록 처리
	@PostMapping("/admin/add")
	public String requestAddCarProc(@Valid @ModelAttribute Car car, BindingResult bindingResult) {
		// 유효성 검사를 위배했을 때
		if(bindingResult.hasErrors()) {
			return "car/addCar";
		}
		
		// 업로드 파일 처리
		MultipartFile carImage = car.getCarImage();
		String saveName = carImage.getOriginalFilename();
		File saveFile = new File(fileDir, saveName);
		
		if(carImage != null && !carImage.isEmpty()) {
			try {
				carImage.transferTo(saveFile);
			} catch(IOException e) {
				e.printStackTrace();
				throw new RuntimeException("도서 이미지 업로드를 실패하였습니다.!", e);
			}
			car.setFileName(saveName);
		} else {
			car.setFileName("no_image.jpg");
		}
		this.carService.addNewCar(car);
		return "redirect:/cars";
	}
	
	// 도서 전체 목록 조회
	
	// 도서 1건 조회
	
	// 도서 삭제
	
	// 도서 수정
	
}
