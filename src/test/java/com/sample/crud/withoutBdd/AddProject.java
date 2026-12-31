package com.sample.crud.withoutBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AddProject {
	@Test
	public void postDatawithoutBDD() {
		JSONObject jsonObj= new JSONObject();
		jsonObj.put("createdBy","Mounika3");
		jsonObj.put("projectName","TekPyramid113");
		jsonObj.put("status","Created");
		jsonObj.put("teamSize",4);
//		projectId=TY_PROJ_3799
		
		
		RequestSpecification req= RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
		Response resp= req.post("http://49.249.29.4:8091/addProject");
		resp.then().log().all();
		resp.then().assertThat().statusCode(201);
		
		
	}

}
