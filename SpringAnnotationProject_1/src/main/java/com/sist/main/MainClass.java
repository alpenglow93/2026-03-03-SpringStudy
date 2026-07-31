package com.sist.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/*
 * 	어노테이션
 * 	1) 메모리 할당용 클래스 선정 (클래스 구분) => 찾기/구분
 * 		***@Controller
 * 			MVC에서 View(JSP) 변환하는 컨트롤러
 * 			=> JSP / ThymeLeaf => 화면 변경
 * 		***@RestController
 * 			JSON / XML 데이터를 반환하는 경우 => Rest API 컨트롤러
 * 			=> 내부적으로 변환이 된다 (자동으로 JSON으로 변환)
 * 		@Component
 * 			=> 메모리 할당 => 일반 클래스
 * 			=> 모든 클래스의 상속 (상위 클래스)
 * 		@Service
 * 			=> 비지니스 로직 계층
 * 				--------- DAO / Manager
 * 			User == DispatcherServlet == Service == DAO == Oracle
 * 						|
 * 					JSP / HTML
 * 		@Repository
 * 			=> DAO : 데이터베이스 연동
 * 		
 * 		@Configuration
 * 			=> XML을 대체 => 순수하게 자바 셋팅
 * 
 * 		***@ControllerAdvice / @RestControllerAdvice
 * 			=> 공통예외처리
 */
public class MainClass {
	public static void main(String[] args) {
		ApplicationContext app = new ClassPathXmlApplicationContext("app.xml");
		
		Member m = (Member)app.getBean("member"); // id명을 지정하지 않았을 경우 클래스 이름을 주되 첫 자는 소문자
		System.out.println(m);
		
		Sawon s = (Sawon)app.getBean("sawon");
		System.out.println(s);
		
		Student st = (Student)app.getBean("student");
		System.out.println(st);
		
		Food f = new Food();
	}
}
