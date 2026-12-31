package reqChaning;

import static io.restassured.RestAssured.given;

import java.util.Random;

import POJOClassLibUtility.ProjectPOJO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Sce1DeleteProj {

	public static void main(String[] args) {
		Random ran = new Random();
		int randomint = ran.nextInt(2000);

		// API-1=> add a project
		ProjectPOJO pojo = new ProjectPOJO("Orange" + randomint, "Created", "Mouni", 4);

		// TY_PROJ_4058

		Response resp = given().contentType(ContentType.JSON).body(pojo).post("http://49.249.29.4:8091/addProject");
		resp.then().assertThat().statusCode(201).log().all();
	}

}
