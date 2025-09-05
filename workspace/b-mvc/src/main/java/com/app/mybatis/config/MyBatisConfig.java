package com.app.mybatis.config;

import java.io.IOException;
import java.io.Reader;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class MyBatisConfig {
	private static SqlSessionFactory sqlSessionFactory;
	
	static {
		String resource = "com/app/mybatis/config/config.xml";
//		resource에 주소값을 담음
		
		try {
			Reader reader = Resources.getResourceAsReader(resource);
			sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
//	그주소값에서 받아온정보를 리더에담음
	
	public static SqlSessionFactory getSqlSessionFactory() {
		return sqlSessionFactory;
	}
//	위에선언한 sqlSessionFactory 를 리턴해서 사용하기위해 선언?
	
}
