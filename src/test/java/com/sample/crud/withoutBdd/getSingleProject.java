package com.sample.crud.withoutBdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class getSingleProject {
	@Test
	public void getProject(){
		Response resp= RestAssured.get("http://49.249.29.4:8091/projects/TY_PROJ_3799");
		resp.then().assertThat().statusCode(200);
		resp.then().log().all();		
	}
}
