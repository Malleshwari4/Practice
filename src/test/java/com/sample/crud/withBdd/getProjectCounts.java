package com.sample.crud.withBdd;

import org.testng.annotations.Test;

import static  io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class getProjectCounts {
	
	@Test
	public void getProjects() {
		given().get("http://49.249.29.4:8091/count-projects")
		.then().assertThat().statusCode(200).log().all();		
	}

}
