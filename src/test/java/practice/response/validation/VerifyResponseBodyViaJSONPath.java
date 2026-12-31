package practice.response.validation;

import static  io.restassured.RestAssured.*;

import io.restassured.response.Response;

public class VerifyResponseBodyViaJSONPath {
	
	public static void main(String[] args) {
		
		 Response resp= given().get("http://49.249.29.4:8091/projects-paginated");
		 resp.then().log().all();
		 resp.jsonPath().get();
	}

}
