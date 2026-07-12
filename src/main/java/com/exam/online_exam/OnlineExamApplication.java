package com.exam.online_exam;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.exam.online_exam.admin.mapper")
public class OnlineExamApplication {

	public static void main(String[] args) {

		SpringApplication.run(OnlineExamApplication.class, args);
	}

}
