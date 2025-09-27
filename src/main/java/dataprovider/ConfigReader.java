package dataprovider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	public static String getProperty(String key)
	{
		Properties pro=new Properties();
		try {
			pro.load(new FileInputStream(new File("C:/Users/lenovo/OneDrive/Documents/seleniummavenproject/config/config.properties")));
		} catch (FileNotFoundException e) {
			System.out.println("could not find the file " + e.getMessage());
		} catch (IOException e) {
			System.out.println("could not load the file " + e.getMessage());
		}
		String Value=pro.getProperty("prodURL");
		return Value;
	}
}
