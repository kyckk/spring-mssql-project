package com.young.admin.dto;

import lombok.Data;

@Data
public class TestDto {
	private Long id;
    private String userName; // DB의 userName 컬럼과 매핑
}
