package practice.PostReqTypes;

import static io.restassured.RestAssured.given;

import java.util.Random;

import POJOClassLibUtility.ProjectPOJO;
import io.restassured.http.ContentType;

public class PostReqWithPIOJOClass {

	public static void main(String[] args) {
		Random ran = new Random();
		int randomint = ran.nextInt(2000);
		ProjectPOJO pojo = new ProjectPOJO("Orange1" + randomint, "Created", "Mouni", 4);

		// TY_PROJ_4058

		given().contentType(ContentType.JSON).body(pojo).post("http://49.249.29.4:8091/addProject").then().assertThat()
				.statusCode(201).log().all();
	}

}
