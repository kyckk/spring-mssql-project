package com.young.demo.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Data
public class BookDto {
	 private Long id;   // Long 타입, MySQL BIGINT와 매칭
	 private String title;
	 private String author;
	 private int price;
}
