package com.young.demo.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.young.demo.mapper.BookMapper;
import com.young.demo.model.BookDto;


import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ExcelService {
	    private final BookService bookService;
	    private final BookMapper bookMapper;
	    public ResponseEntity<byte[]>  downloadExcel() throws IOException {
	        // 예시 데이터
	        List<BookDto> books = bookService.findAll();
	     
	        // Excel 워크북 생성
	        Workbook workbook = new XSSFWorkbook();  // .xlsx 파일 생성
	        Sheet sheet = workbook.createSheet("Books");

	        // 헤더 행 생성
	        Row headerRow = sheet.createRow(0);
	        String[] columns = {"ID", "제목", "저자", "가격"};
	        for (int i = 0; i < columns.length; i++) {
	            Cell cell = headerRow.createCell(i);
	            cell.setCellValue(columns[i]);
	        }

	        // 데이터 행 추가
	        int rowNum = 1;
	        for (BookDto book : books) {
	            Row row = sheet.createRow(rowNum++);
	            row.createCell(0).setCellValue(book.getId());
	            row.createCell(1).setCellValue(book.getTitle());
	            row.createCell(2).setCellValue(book.getAuthor());
	            row.createCell(3).setCellValue(book.getPrice());
	        }

	        // ByteArrayOutputStream으로 파일을 저장
	        ByteArrayOutputStream bos = new ByteArrayOutputStream();
	        workbook.write(bos);
	        workbook.close();

	        // 바이트 배열로 변환
	        byte[] excelData = bos.toByteArray();

	        // 파일 다운로드 응답 설정
	        HttpHeaders headers = new HttpHeaders();
	        headers.add("Content-Disposition", "attachment; filename=books.xlsx");

	        return new ResponseEntity<>(excelData, headers, HttpStatus.OK);
	    }
	    
	    public String uploadExcel( MultipartFile file) throws IOException {
	        if (file.isEmpty()) {
	            throw new IllegalArgumentException("엑셀 파일을 선택해 주세요.");
	        }
	        List<HashMap<String, Object>> books = new ArrayList<>();
	        HashMap<String, Object> bookMap =null;
	        List<HashMap<String, Object>> deleteId = new ArrayList<>();
	        HashMap<String, Object> deleteMap =null;
	        // 엑셀 파일을 처리
	        try (InputStream is = file.getInputStream()) {
	            Workbook workbook = new XSSFWorkbook(is);
	            Sheet sheet = workbook.getSheetAt(0);  // 첫 번째 시트

	            for (Row row : sheet) {
	                if (row.getRowNum() == 0) continue;  // 헤더 행은 무시
	                bookMap= new HashMap<>();
	                bookMap.put("id", (int) row.getCell(0).getNumericCellValue());
	                bookMap.put("title", row.getCell(1).getStringCellValue());
	                bookMap.put("author", row.getCell(2).getStringCellValue());
	                bookMap.put("price", (int) row.getCell(3).getNumericCellValue());
	                books.add(bookMap);
	                deleteMap= new HashMap<>();
	                deleteMap.put("id", (int) row.getCell(0).getNumericCellValue());
	                deleteId.add(deleteMap);
	              
	                // 도서 정보를 DB에 저장
	               // bookMapper.uploadExcel(title, author, price);
	            }
	            System.out.println("---------------------------");
	            System.out.println(deleteId);
	            //syncDatabaseWithExcel(deleteId);
	            bookMapper.uploadExcel(books);
	            System.out.println("---------------------------");
	           // System.out.println(books);
	            return "엑셀 파일 업로드 및 처리 완료!";
	        } catch (IOException e) {
	            throw new IOException("엑셀 파일 처리 중 오류가 발생했습니다.", e);
	        }
	       
	        
	    }
	    @Transactional
	    private void syncDatabaseWithExcel(List<HashMap<String, Object>> deleteId) {
			
	    	List<HashMap<String, Object>> result =bookMapper.syncDatabaseWithExcel(deleteId);
			System.out.println(result);
		}

		
}
