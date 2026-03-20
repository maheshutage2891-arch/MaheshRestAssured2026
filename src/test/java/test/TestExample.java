package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

public class TestExample {

	@Test
	public void test_1(){
		
		
		Response response = get("https://myfakeapi.com/api/users/1");
		
		System.out.println(response.getStatusCode());
		System.out.println(response.getTime());
		System.out.println(response.getStatusLine());
		System.out.println(response.getBody().asString());
		System.out.println(response.getHeader("content-type"));
		System.err.println();
		
		int statusCode = response.getStatusCode();
		
		Assert.assertEquals(statusCode, 200);
		
	}
	
	@Test
	
	public void test_2() {
		
		baseURI = "https://myfakeapi.com/api/";
		
		given().
		  get("/users").
		then().
		  statusCode(200).
		body("Users[0].id", equalTo(1)).
		log().
		all();
		
		
	}


}
