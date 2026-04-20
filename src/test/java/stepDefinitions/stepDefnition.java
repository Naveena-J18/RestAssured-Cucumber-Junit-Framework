package stepDefinitions;

import static io.restassured.RestAssured.*;
import static org.junit.Assert.*;

import java.io.IOException;

import io.cucumber.java.en.*;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.ApiResources;
import resources.TestDataBuilder;
import resources.Utils;

public class stepDefnition extends Utils{

	RequestSpecification request;
	ResponseSpecification responseSpec;
	Response response;
	Response responseBody;
	static String placeId;
	
	
	@Given("Add place payload	with {string},{string},{string}")
	public void add_place_payload_with(String name, String address, String language) throws IOException {
		
		TestDataBuilder data= new TestDataBuilder();
		
		 request =given().spec(rquestSpecification())
					.body(data.addPlacePayload(name, address, language));
	}
	
	
	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String resource, String method) {
		
	  responseSpec=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	  
	     ApiResources resourceAPI= ApiResources.valueOf(resource);
	     String APIresource=resourceAPI.getResource();
	     System.out.println(APIresource);
	     
	     if(method.equalsIgnoreCase("POST"))
	     {
	     
		 response= request.when().post(APIresource);
	     }
	     else if(method.equalsIgnoreCase("GET"))
	     {
	    	 response= request.when().get(APIresource);
	     }
	     else if(method.equalsIgnoreCase("DELETE"))
	     {
	    	 response= request.when().delete(APIresource);
	     }
				
		
		responseBody=response.then().spec(responseSpec).extract().response();
		placeId=getJsonPath(responseBody, "place_id");
	}
	
	
	@Then("the API call got sucess with Status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
	   
		assertEquals(responseBody.getStatusCode(), int1.intValue());
	}
	
	
	@Then("{string} in response body is {string}")
	public void in_response_body_is(String key, String value) {
		
	 assertEquals(getJsonPath(responseBody, key), value);
	}
	
	@Then("verify placeID created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String actualName, String source) throws IOException {
	    
		
		 request = given().spec(rquestSpecification())
				 .queryParam("place_id", placeId );
		        user_calls_with_http_request(source, "GET");
		        String expectedName = getJsonPath(responseBody, "name");
		        assertEquals(expectedName, actualName);
	}
	
	@Given("delete place payload")
	public void delete_place_payload() throws IOException {
	   request= given().spec(rquestSpecification()).body("{\r\n    \"place_id\":\""+placeId+"\"\r\n}");
	   user_calls_with_http_request("DeletePlaceAPI", "delete");
	   
	}
}
