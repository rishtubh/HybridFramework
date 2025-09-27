package dataprovider;

import org.testng.annotations.DataProvider;

public class customdataprovider {

	@DataProvider(name = "logindetails")
	public static Object[][] getData() 
	{
		Object[][] arr = ExcelReader.getDataFromSheet("Login");
		return arr;
	}

}
