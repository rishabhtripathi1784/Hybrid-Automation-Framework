package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	static Properties prop;

	static {

		try {

			prop = new Properties();

			FileInputStream fis = new FileInputStream("src/test/resources/config.properties");

			prop.load(fis);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static String getBaseURI() {
		String env = prop.getProperty("env");
		if (env == null)
			env = "qa";

		return prop.getProperty(env + ".baseURI");

	}

	public static String getApiKey() {
		return prop.getProperty("apiKey");
	}

	public static String getContentType() {
		return prop.getProperty("contentType");
	}

}