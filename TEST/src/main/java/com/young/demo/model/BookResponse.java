package com.young.demo.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class BookResponse {
    private List<BookDto> books;       // 도서 목록
    private long totalCount;           // 전체 도서 수
    private int currentPage;           // 현재 페이지
    private int totalPages;            // 전체 페이지 수
    private int startPage;             // 시작 페이지 (Vue에서 처리하는 pageGroup 계산을 위한)
    private int endPage;               // 끝 페이지 (Vue에서 처리하는 pageGroup 계산을 위한)

    public BookResponse(List<BookDto> books, long totalCount, int currentPage, int size) {
        this.books = books;
        this.totalCount = totalCount;
        this.currentPage = currentPage;

        // 페이징 계산
        this.totalPages = (int) Math.ceil((double) totalCount / size);

        // 페이지 그룹 계산 (5개씩 묶어서)
        this.startPage = ((currentPage - 1) / 5) * 5 + 1; // 시작 페이지
        this.endPage = Math.min(startPage + 4, totalPages); // 끝 페이지
    }

    @Override
    public String toString() {
        return "BookResponse{" +
                "books=" + books +
                ", totalCount=" + totalCount +
                ", currentPage=" + currentPage +
                ", totalPages=" + totalPages +
                ", startPage=" + startPage +
                ", endPage=" + endPage +
                '}';
    }
}