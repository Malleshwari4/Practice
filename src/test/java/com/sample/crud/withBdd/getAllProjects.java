package com.sample.crud.withBdd;

import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;

import  static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class getAllProjects {
	
	@Test
	public void getDataFromServer() {
		 given().get("http://49.249.29.4:8091/projects")
		 .then().assertThat().statusCode(200)
		.log().all();
		
	}

}
