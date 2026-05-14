CREATE TABLE `book` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '책 고유 ID (PK)',
  `title` varchar(255) NOT NULL COMMENT '책 제목',
  `author` varchar(255) DEFAULT NULL COMMENT '저자',
  `price` int NOT NULL COMMENT '가격',
  PRIMARY KEY (`id`)
) COMMENT='도서 정보 테이블';

INSERT INTO book (title, author, price) VALUES
('자바의 정석', '남궁성', 30000),
('스프링 부트 입문', '김영한', 25000),
('SQL 첫걸음', '미즈노 아키라', 22000),
('클린 코드', '로버트 C. 마틴', 28000),
('이펙티브 자바', '조슈아 블로크', 35000);