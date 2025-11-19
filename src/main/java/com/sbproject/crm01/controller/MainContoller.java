package com.sbproject.crm01.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sbproject.crm01.entity.Member;
import com.sbproject.crm01.service.MemberService;

import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

@Log
@RequiredArgsConstructor
@Controller
public class MainContoller {
	
	private final MemberService memberService;
	
	// 역할에 따른 웹사이트로 이동
	
	// 일반 회원 (Role.USER) - 회원가입, 로그인, 구매상담, 시승신청
	@GetMapping("/")
	public String requestMain() {
		return "redirect:/cars";
	}
	
	// 딜러(매니저 (Role.MANAGER)) - 회원관리, 구매관리, 시승관리
	@GetMapping("/manager")
	public String requestManagerMain() {
		return "redirect:/manager/profile";
	}
	
	@GetMapping("/manager/profile")
	public String requestManagerProfile(Model model) {
		Member manager = memberService.findByMemberId("manager");
		log.info("manager::: " + manager);
		model.addAttribute("manager", manager);
		
		List<Member> memberList = memberService.findByRole("USER");
		log.info("memberList ::: " + memberList.toString());
		model.addAttribute(memberList);
		return "/manager/profile";
	}
	@GetMapping("/manager/notifications")
	public String requestManagerNotifications() {
		return "/manager/notifications";
	}
	@GetMapping("/manager/tables")
	public String requestManagerTables() {
		return "/manager/tables";
	}
	@GetMapping("/manager/billing")
	public String requestManagerBilling() {
		return "/manager/billing";
	}
	
	
	// 관리자 (Role.ADMIN) - 실적 확인 
	@GetMapping("/admin")
	public String requestAdminMain() {
		return "redirect:/admin/profile";
	}
	
	@GetMapping("/admin/profile")
	public String requestAdminProfile() {
		
		return "/admin/profile";
	}
	
	@GetMapping("/admin/dashboard")
	public String requestAdminDashboard() {
		return "/admin/dashboard";
	}
	@GetMapping("/admin/map")
	public String requestAdminMap() {
		return "/admin/map";
	}

}
