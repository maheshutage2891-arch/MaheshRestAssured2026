package test;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

public class PutPatchAndDelete {

	@Test
	public void testPutAPI() {
		
		Map<String, Object> requestBody = new HashMap<String, Object>();
		
		JSONObject request = new JSONObject(requestBody);
		requestBody.put("name", "Mahesh");
		requestBody.put("job", "Tester");
		//System.out.println(requestBody);
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://reqres.in/api";
		
		given().
		header("x-api-key", "reqres_e4022a914980480491245487d9e6ccc5").
		header("Content-Type", "application/json").
		accept("application/json").
		body(request.toJSONString()).
		when().
		  put("/users/2").
		then().
		  statusCode(200).
		  log().
		  all(); 
	}
	
	@Test
	public void testPatchAPI() {
		
		Map<String, Object> requestBody = new HashMap<String, Object>();
		
		JSONObject request = new JSONObject(requestBody);
		requestBody.put("name", "Mahesh");
		requestBody.put("job", "Tester");
		//System.out.println(requestBody);
		
		System.out.println(request.toJSONString());
		
		baseURI = "https://reqres.in";
		
		given().
		header("x-api-key", "reqres_e4022a914980480491245487d9e6ccc5").
		header("Content-Type", "application/json").
		accept("application/json").
		body(request.toJSONString()).
		when().
		  patch("/api/users/2").
		then().
		  statusCode(200).
		  log().
		  all(); 
	}
	
	@Test
	public void testDeleteAPI() {
		
		baseURI = "https://reqres.in";
		
		given().
		header("x-api-key", "reqres_e4022a914980480491245487d9e6ccc5").
		header("Content-Type", "application/json").
		accept("application/json").
		when().
		  delete("/api/users/2").
		then().
		  statusCode(204).
		  log().
		  all(); 
	}
	
}
