package com.misaki.portal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.misaki.portal.service.ArchiveService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/archives")
public class ArchiveController {
	//DI
	private final ArchiveService service;

	//一覧・検索のメソッド
	@GetMapping()
	public String list(@RequestParam(name = "q", required = false) String q,
			Model model) {
		String keyword = service.normalizeSearchKeyword(q);
		model.addAttribute("keyword", keyword);
		return "archive/list";
	}
}
