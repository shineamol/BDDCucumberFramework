package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesClass {
	 static Properties prop=new Properties();

	public static String getValueBykey(String key) throws IOException
	{
		String propFilePath=System.getProperty("user.dir")+"/src/test/resources/config.properties";
		FileInputStream fis =new FileInputStream(propFilePath);
		prop.load(fis);
		String value = prop.getProperty(key).toString();
		
		return value;

		
	}

}
