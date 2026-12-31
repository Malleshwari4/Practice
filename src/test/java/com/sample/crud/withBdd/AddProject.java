package com.sample.crud.withBdd;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import static io.restassured.RestAssured.*;

import java.util.HashMap;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AddProject {
	@Test
	public void postDatawithoutBDD() {
		HashMap<String,Object> map = new HashMap();
		map.put("createdBy", "Mounika122");
		map.put("projectName", "TekPyramid13");
		map.put("status", "Created");
		map.put("teamSize", 4);
//		projectId=TY_PROJ_3799

		given().contentType(ContentType.JSON).body(map).post("http://49.249.29.4:8091/addProject")
				.then().assertThat().statusCode(201).log().all();


	}

}
