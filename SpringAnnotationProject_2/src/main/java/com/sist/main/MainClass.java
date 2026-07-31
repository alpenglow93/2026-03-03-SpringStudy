package com.sist.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import com.sist.auto.Oracle;

@Component // ("mc") id를 지정하고 싶으면 여기에 이렇게
public class MainClass {

	@Autowired
	@Qualifier(value = "mySQLDB") // @Autowired만 사용하면 같은 클래스를 여러개 가져올때 무엇을 가져올지 몰라 에러 발생 => @Qualifier로 지정
	private Oracle ora;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext app = new ClassPathXmlApplicationContext("app.xml");
		MainClass mc = (MainClass)app.getBean("mainClass"); // id를 지정하지 않으면 첫자가 소문자가 된 클래스명이 기본 id
		mc.ora.connection();
		mc.ora.disconnection();
		
	}

}
