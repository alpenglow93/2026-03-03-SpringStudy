package com.sist.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sist.mapper.DeptMapper;
import com.sist.vo.DeptVO;

import java.util.*;
/*
 * 	@Autowired 의 Target
 * 	CONSTRUCTOR, METHOD, PARAMETER, FIELD, ANNOTATION_TYPE
 * 	
 * 	public class A
 * 	{
 * 		@Autowired ==> FIELD
 * 		private B b;
 * 			
 * 		@Autowired ==> CONSTRUCTOR
 * 		public A(){}
 * 
 * 		@Autowired ==> METHOD
 * 		public void display(@Autowired B b){}
 * 								|==> PARAMETER
 * 
 * 		@Autowired ==> ANNOTATION_TYPE
 * 		@Qualifier
 * 	}
 */
@Repository // 클래스 위에만 사용 가능 (TYPE)
public class DeptDAO {
	@Autowired // Autowired 사용은 객체 주소 클래스 내부
	private DeptMapper mapper;
	
	public List<DeptVO> deptListData()
	{
		return mapper.deptListData();
	}
}
