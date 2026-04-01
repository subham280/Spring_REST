package com.qsp.controllers;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.dtos.ApiResponse;
import com.qsp.dtos.DemoDto;

@RestController
public class DemoController {

	@GetMapping("/string")
	public ApiResponse getStringData() {
		return new ApiResponse(true, "string", "Hello World");
	}

	@GetMapping("/array")
	public ApiResponse getArray() {
		return new ApiResponse(true, "array", new int[] { 1, 2, 3 });
	}

	@GetMapping("/collection")
	public ApiResponse getCollection() {
		return new ApiResponse(true,"array",List.of(3, 2, 1, 4));
	}

	@GetMapping("/Map")
	public ApiResponse getMap() {
		Map<String, Integer> map=Map.of("One", 1, "Two", 2, "Three", 3);
		return new ApiResponse(true,"object",map);
	}

	@GetMapping("/dto")
	public ApiResponse getdto() {
		DemoDto dto=new DemoDto(10, "Sanstha chalu");
		return new ApiResponse(true,"object",dto);
	}

}