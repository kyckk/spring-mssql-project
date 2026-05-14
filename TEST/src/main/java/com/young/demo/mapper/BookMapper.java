package com.young.demo.mapper;


import com.young.demo.model.BookDto;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

@Mapper  // MyBatis가 Mapper로 인식하도록 하는 어노테이션
public interface BookMapper {
    List<BookDto> findAll();
    List<BookDto> selectAllBooks(@Param("limit")int limit, @Param("offset")int offset);
    List<BookDto> searchBooks(@Param("author") String author, @Param("offset") int offset, @Param("size") int size);
    int totalCount();
    int totalAuthorCount(@Param("author") String author);
    void uploadExcel(List<HashMap<String, Object>> books);
    void createBook(BookDto bookDto);
    void updateBook(BookDto bookDto);
    void deleteBook(int id);
    int isfresh();
	List<HashMap<String, Object>> syncDatabaseWithExcel(List<HashMap<String, Object>> deleteId);
}
