package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException
	{
		stepDefnition step= new stepDefnition();
		if(stepDefnition.placeId==null)
		{
			step.add_place_payload_with("Arhushi", "Dobbospet,Nelamagala", "Telugu");
			step.user_calls_with_http_request("AddPlaceAPI", "POST");
			step.verify_place_id_created_maps_to_using("Test", "GetPlaceAPI");
		}
		
	}
}
