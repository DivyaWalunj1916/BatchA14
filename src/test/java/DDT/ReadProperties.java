package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties {

	public void properties() throws IOException {
		
		//step-1 create object for properties
		Properties prop=new Properties();
		//step-2 create stream = 
		FileInputStream fis = new FileInputStream(".src\\main\\resources\\Configuration.properties");
		//step-3 load inside properties
		prop.load(fis);
		//step-4 read data
		String browser=prop.getProperty("browser");
		System.out.println("browser");
		String url=prop.getProperty("url");
		System.out.println("url");
		String username=prop.getProperty("username");
		System.out.println("username");
		String password=prop.getProperty("password");
		System.out.println("password");
	}
}
