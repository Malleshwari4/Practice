package practice.PostReqTypes;

import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.http.ContentType;

public class PostReqWithJSONFile {
	public static void main(String[] args) {

		File fl= new File("./jsonFile_RestAssured.json");
		given().contentType(ContentType.JSON).body(fl).post("http://49.249.29.4:8091/addProject")
		.then().assertThat().statusCode(201).log().all();

	}

}
