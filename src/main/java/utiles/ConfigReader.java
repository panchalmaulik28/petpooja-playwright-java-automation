package utiles;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	static Properties prop;

	static {
		try {
			FileInputStream file = new FileInputStream("./src/main/resources/config/config.properties");
			prop = new Properties();
			prop.load(file);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String getKeyValue(String key) {
		return (String) prop.get(key);
	}
}