package base;


import org.testng.annotations.BeforeSuite;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

public class APIBase {
	
	public static RequestSpecification requestSpec;
	
	@BeforeSuite
	public void setup() {
		 requestSpec = new RequestSpecBuilder()
	                .setBaseUri(ConfigReader.getBaseURI())
	                .addHeader("x-api-key", ConfigReader.getApiKey())
	                .addHeader("Content-Type", ConfigReader.getContentType())
	                .build();
		
	}

}
