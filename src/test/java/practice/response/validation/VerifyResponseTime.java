package practice.response.validation;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class VerifyResponseTime {
	public static void main(String[] args) {
		
		 Response resp= given().get("http://49.249.29.4:8091/projects");
				 resp.then().log().all();
		 long timTaken= resp.time();
		 long timTakenSec= resp.timeIn(TimeUnit.SECONDS);
		 System.out.println(timTaken);
		 System.out.println(timTakenSec);
		 
		 resp.then().assertThat().time(Matchers.lessThan(900L));
		 resp.then().assertThat().time(Matchers.greaterThan(300L));
		 resp.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));
		 
	}

}
