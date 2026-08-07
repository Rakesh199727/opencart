package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	private static ConfigReader configReader;
	private static Properties properties;
	
	private ConfigReader()
	{
		properties = new Properties();
		try
		{
			FileInputStream fis = new FileInputStream( System.getProperty("user.dir")
				    + "/src/test/resources/application.properties");
			
			properties.load(fis);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static ConfigReader getInstance()
	{
		if(configReader == null)
		{
			configReader = new ConfigReader();
		}
		
		return configReader;
	}
	
	public String getProperty(String key)
	{
		return properties.getProperty(key);
	}

}
