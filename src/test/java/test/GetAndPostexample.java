package test;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import java.util.HashMap;
import java.util.Map;

public class GetAndPostexample {
	

	 // @Test
//	public void testGetAPI() {
//	
//		baseURI = "https://reqres.in/api";
//		
//		given().
//		relaxedHTTPSValidation().header("x-api-key", "reqres_e4022a914980480491245487d9e6ccc5").
//		  get("/users?page=2").
//		then().
//		  statusCode(200).
//		  body("data[4].first_name", equalTo("George")).
//		  body("data.first_name", hasItems("Rachel", "George", "Tobias"));
		 // log().
		//  all(); 
	//} 

	@Test
	public void testPostAPI() {
		
		Map<String, Object> requestBody = new HashMap<String, Object>();
		
		JSONObject json = new JSONObject(requestBody);
		requestBody.put("name", "Mahesh");
		requestBody.put("job", "Tester");
		//System.out.println(requestBody);
		
		System.out.println(json.toJSONString());
		
		baseURI = "https://reqres.in/api";
		
		given().
		header("x-api-key", "reqres_e4022a914980480491245487d9e6ccc5").
		header("Content-Type", "application/json").
		accept("application/json").
		body(json.toJSONString()).
		when().
		  post("/users").
		then().
		  statusCode(201).
		  log().
		  all(); 
	}
	
}
