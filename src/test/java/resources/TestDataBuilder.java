package resources;

import java.util.List;

import pojo.AddPlace;
import pojo.Location;

public class TestDataBuilder {

	public AddPlace addPlacePayload(String name, String address, String language) {
		
		AddPlace addPlace = new AddPlace();
		addPlace.setAccuracy("50");
		addPlace.setAddress(address);
		addPlace.setLanguage(language);	
		addPlace.setName(name);
		addPlace.setPhone_number("(+91) 983 893 3937");
		addPlace.setWebsite("http://google.com");
		addPlace.setTypes(List.of("shoe park", "shop"));	
		Location loc= new Location();
		loc.setLat(-38.383494);
		loc.setLng(33.427362);
		addPlace.setLocation(loc);
		 
		return addPlace;
	}
}
