package Pet_package;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.concurrent.TimeUnit;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.specification.RequestSenderOptions;

public class get_request {
	
	
	//@Test
	public void get_request()
	{
		given().
		when()
			.get("https://petstore.swagger.io/v2/pet/findByStatus?status=available")
		.then()
			.log().all();
		
	}
	
	//@Test
	public void getoneID_request()
	{
		//Response res =
		given().
		when()
			.get("https://petstore.swagger.io/v2/pet/36782")
		.then()
			.log().all()
			.time(lessThan(3000L))
			.statusCode(200)
			.body("id", equalTo(36782))
			.body("name", equalTo("ConcurrentPet6"))
			.body("status", equalTo("available"));
		
		
		
		//String jsonstring = res.jsonPath().getString("status");
		//Assert.assertEquals(jsonstring, "available");
		
	}
	
	//@Test
	public void post_request() {

	    JSONObject body = new JSONObject();

	    // Main fields
	    body.put("id", 0);
	    body.put("name", "doggie");
	    body.put("status", "available");

	    // Category object
	    JSONObject category = new JSONObject();
	    category.put("id", 0);
	    category.put("name", "string");

	    body.put("category", category);

	    // photoUrls array (MUST be JSONArray)
	    JSONArray photoUrls = new JSONArray();
	    ((RequestSenderOptions<Response>) photoUrls).put("https://example.com/photo1.jpg");

	    body.put("photoUrls", photoUrls);

	    // Tags array (MUST be JSONArray of objects)
	    JSONObject tag = new JSONObject();
	    tag.put("id", 0);
	    tag.put("name", "string");

	    JSONArray tags = new JSONArray();
	    ((RequestSenderOptions<Response>) tags).put();

	    body.put("tags", tags);

	    given()
	        .contentType("application/json")
	        .body(body.toString())
	        .log().all()
	    .when()
	        .post("https://petstore.swagger.io/v2/pet")
	    .then()
	        .statusCode(200)
	        .log().all();
	}

	
	
	
	
	
	
	
	
}
