package com.young.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.young.admin.dto.TestDto;
import com.young.admin.mapper.TestMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TestService {

    private final TestMapper testMapper;

    public List<TestDto> getIds() {
        return testMapper.selectIds();
    }
}