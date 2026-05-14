package com.young.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.young.demo.mapper.BookMapper;

import com.young.demo.model.BookDto;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class BookService {
	 private final BookMapper bookMapper;
	 
	 public List<BookDto> findAll(){
		 return bookMapper.findAll();
	 } 
	 
	 public List<BookDto> selectAllBooks(int page, int size) {
	        int offset = (page - 1) * size;  // OFFSET 계산 (0-based index)
	        return bookMapper.selectAllBooks(size, offset);  // limit과 offset 전달
	    }
	  public List<BookDto> searchBooks(String author, int page, int size) {
	        int offset = (page - 1) * size;
	        System.out.println(author);
	        System.out.println(offset);
	        System.out.println(size);
//	        System.out.println("================"+bookMapper.searchBooks(author, size, offset));
	     
	        return bookMapper.searchBooks(author, offset, size); // DTO로 검색된 도서 목록 반환
	    }
	public int  totalCount() {
		return bookMapper.totalCount();
	}
	public int totalAuthorCount(String author) {
		return bookMapper.totalAuthorCount(author);
	}

	public void createBook(BookDto bookDto) {
		
		 bookMapper.createBook(bookDto);
		
	}
	// 도서 수정
    public void updateBook(BookDto bookDto) {
        bookMapper.updateBook(bookDto);
    }

    // 도서 삭제
    public void deleteBook(int id) {
        bookMapper.deleteBook(id);
    }
    
    //
    public int isfresh() {
    	return bookMapper.isfresh();
    }
}
