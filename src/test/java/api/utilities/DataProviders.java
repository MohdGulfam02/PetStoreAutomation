package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "Data")
	public String [][] getAlldata() throws IOException{
		
		String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
		XLUtitlity xl = new XLUtitlity(path);
		int rownum = xl.getRowCount("Sheet1");   // total rows including header
		int colcount = xl.getCellCount("Sheet1", 1);

		int dataRows = rownum - 1;   // exclude header
		String apidata[][] = new String[dataRows][colcount];

		for (int i = 1; i <= dataRows; i++) {
		    for (int j = 0; j < colcount; j++) {
		        apidata[i-1][j] = xl.getCellData("Sheet1", i, j);
		    }
		}
		return apidata;
	}
	
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException {
		
		String path = System.getProperty("user.dir") + "//testData//Userdata.xlsx";
		XLUtitlity xl = new XLUtitlity(path);
		
		int rownum = xl.getRowCount("Sheet1");   // total rows including header
		int dataRows = rownum - 1;               // only data rows

		String apidata[] = new String[dataRows];

		for (int i = 1; i <= dataRows; i++) {
		    apidata[i-1] = xl.getCellData("Sheet1", i, 1);
		}
		return apidata;
	}
	
}
