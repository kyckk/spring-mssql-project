package com.young.admin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.young.admin.dto.TestDto;

@Mapper
public interface TestMapper {
    List<TestDto> selectIds();
}