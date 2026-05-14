package com.young.demo.controller;


import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.young.demo.mapper.BookMapper;

import com.young.demo.model.BookDto;
import com.young.demo.model.BookResponse;
import com.young.demo.service.BookService;
import com.young.demo.service.ExcelService;

import lombok.RequiredArgsConstructor;


import java.io.IOException;

import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor

public class BookController {
    private final BookMapper bookMapper;
    private final BookService bookService;
    private final ExcelService excelService;


    // 1️⃣ MyBatis로 도서 목록 조회
    @GetMapping("/mybatis")
    public List<BookDto> books() {
        System.out.println(bookMapper.findAll());
        return bookMapper.findAll(); // findAll()에서 반환된 Book 목록을 클라이언트에게 반환
    }

    // 3️⃣ 도서 추가
    @PostMapping
    public String createBook(@RequestBody BookDto bookDto) {
//    	Long maxId = (long)bookService.isfresh();
//    	System.out.println("maxId="+maxId);
//    	if(maxId== -1) {
//    		 bookService.createBook(bookDto);
//    	 }else{
//    		 bookDto.setId(maxId);
//    		 bookService.createBook(bookDto);
//    	 };
    	bookService.createBook(bookDto);
    	return "추가 성공하셨습니다.";
    }

    // 도서 수정
    @PutMapping("/{id}")
    public String updateBook(@PathVariable("id") Long id, @RequestBody BookDto bookDto) {
        bookDto.setId(id); // 클라이언트에서 `id`는 전달하지 않지만, 경로에서 받아와서 설정
        bookService.updateBook(bookDto);
        return "Book updated successfully!";
    }

    // 도서 삭제
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable("id") int id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }


    // 7️⃣ 페이징 처리된 도서 목록 조회
    @GetMapping("/selectAllBooks")
    public BookResponse selectAllBooks(@RequestParam(name = "page", defaultValue = "1") int page,
                                       @RequestParam(name = "size", defaultValue = "5") int size) {
    	  // 1. 전체 도서 목록 가져오기
        List<BookDto> books = bookService.selectAllBooks(page, size);
        
        // 2. 전체 도서 수 계산
        long totalCount = bookService.totalCount();
   
        // 3. BookResponse 반환 (페이징 계산은 BookResponse에서 처리됨)
        return new BookResponse(books, totalCount, page, size);
    }

    // 8️⃣ 도서 검색
    @GetMapping("/searchBooks")
    public BookResponse  searchBooks(@RequestParam(name = "page", defaultValue = "1") int page,
            						 @RequestParam(name = "size", defaultValue = "5") int size,
            						 @RequestParam(name = "author", defaultValue = "") String author) {
        //System.out.println(bookService.searchBooks(author,page, size));
  	  // 1. 전체 도서 목록 가져오기
        List<BookDto> books = bookService.searchBooks(author,page, size);
        //System.out.println("!!!!!!!!!!!"+bookService.searchBooks(author,page, size));
        // 2. 전체 도서 수 계산
        long totalCount = bookService.totalAuthorCount(author);
        System.out.println(totalCount);
        // 3. BookResponse 반환 (페이징 계산은 BookResponse에서 처리됨)
        return new BookResponse(books, totalCount, page, size);
    }
    
    
    @GetMapping("/downloadExcel")
    public ResponseEntity<byte[]>  downloadExcel() throws IOException {
    	return excelService.downloadExcel();
    }
    @PostMapping("/uploadExcel")
    public String uploadExcel(@RequestParam("file") MultipartFile file) throws IOException {
    	System.out.println("file="+file);
    	excelService.uploadExcel(file); 
    	return "";
    }
}