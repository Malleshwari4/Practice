package com.sample.crud.withBdd;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class getSingleProject {
	@Test
	public void getProject(){
		given().get("http://49.249.29.4:8091/projects/TY_PROJ_3799")
		.then().assertThat().statusCode(200).log().all();		
	}
}
