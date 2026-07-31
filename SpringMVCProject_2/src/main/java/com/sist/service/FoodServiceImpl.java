package com.sist.service;

import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.sist.dao.FoodDAO;
import com.sist.vo.FoodVO;


@Service
@RequiredArgsConstructor
// »ý¼ºÀÚ => @Autowired
public class FoodServiceImpl implements FoodService
{
	private final FoodDAO dao;

	@Override
	public List<FoodVO> foodListData(int start) {
		// TODO Auto-generated method stub
		return dao.foodListData(start);
	}

	@Override
	public int foodTotalPage() {
		// TODO Auto-generated method stub
		return dao.foodTotalPage();
	}

}
