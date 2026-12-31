package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;



public class updateProject {
	
	@Test
	public void updateProject() {
		JSONObject jsonObj= new JSONObject();
		jsonObj.put("projectName", "TPyramid");
		
//		ResponseSpecification resp=RestAssured.given();
		RequestSpecification req= RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
		Response resp= req.put("http://49.249.29.4:8091/projects/TY_PROJ_3799");
		resp.then().assertThat().statusCode(200);
		resp.then().log().all();
			
	}

}
