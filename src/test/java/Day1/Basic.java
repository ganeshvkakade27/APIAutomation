package Day1;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class Basic {
	
	int id;
	
	@Test(priority=1)
	void getuser()
	{
		String auth="reqres-free-v1";
		given()
		.header("x-api-key",auth)
		
		.when()
			.get("https://reqres.in/api/users?page=2")
		
		.then()
			.statusCode(200)
			.body("page", equalTo(2))
			.time(lessThan(2L), TimeUnit.SECONDS)
			.log().all();
			
	}

	@Test(priority=2)
	void createUser()
	{
		
		given()
		
		.when()
		.post("https://reqres.in/api/users")
		
		.then()
		;
		
	}
}
