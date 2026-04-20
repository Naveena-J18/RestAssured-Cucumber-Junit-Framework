

Feature: Validating place API's

@AddPlace
Scenario Outline: Verify if place is being successfully added using AddPlace API
		Given Add place payload	with "<name>","<address>","<language>"
		When user calls "AddPlaceAPI" with "Post" http request
		Then the API call got sucess with Status code 200
		And "status" in response body is "OK"
		And "scope" in response body is "APP"
		And verify placeID created maps to "<name>" using "GetPlaceAPI"
		
Examples:
			|name      |address     |language  |
			|Navi Home |sira,tumkur |Kannada |

@DeletePlace			
Scenario: verify deletePlace API
     Given delete place payload	
		 When user calls "DeletePlaceAPI" with "Delete" http request
		 Then the API call got sucess with Status code 200
		 And "status" in response body is "OK"
