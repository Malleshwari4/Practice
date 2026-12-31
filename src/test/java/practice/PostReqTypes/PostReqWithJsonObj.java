package practice.PostReqTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import com.google.gson.JsonObject;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PostReqWithJsonObj {
	@Test
	public void postDatawithoutBDD() {
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("createdBy", "Mounika122");
		jsonObj.put("projectName", "TekPyramid13");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 4);
//		projectId=TY_PROJ_3799

		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).post("http://49.249.29.4:8091/addProject")
				.then().assertThat().statusCode(201).log().all();


	}

}
