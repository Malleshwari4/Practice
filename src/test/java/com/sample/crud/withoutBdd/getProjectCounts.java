package com.sample.crud.withoutBdd;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class getProjectCounts {
	
	@Test
	public void getProjects() {
		Response resp= RestAssured.get("http://49.249.29.4:8091/count-projects");
		resp.then().assertThat().statusCode(200);
		resp.then().log().all();		
	}

}
