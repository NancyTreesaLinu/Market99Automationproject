package testpackage;

import org.testng.annotations.Test;

import basepackage.BaseclassMarket99;
import pagepackage.PageclassMarket99;
import utilities.ExcelUtilitiesMarket99;

public class TestclassMarket99 extends BaseclassMarket99 {
@Test
public void markett99()
{
	PageclassMarket99 ob=new PageclassMarket99 (driver);
	String xl =("\"C:\\Users\\Nancy\\OneDrive\\Desktop\\Markett99.xlsx\"");
	String Sheet="Sheet1";
	int rowCount = ExcelUtilitiesMarket99.getRowCount(xl, Sheet);
	for(int i=1;i<=rowCount;i++)
	{
		String UserName = ExcelUtilitiesMarket99.getCellValue(xl, Sheet, i, 0);
		System.out.println("User name-----------"+UserName);
		String pwd=ExcelUtilitiesMarket99.getCellValue(xl, Sheet, i, 1);
		System.out.println("Password-----------"+pwd);
	ob.titleVeri();
	ob.loginmain();
	ob.collection();
	ob.firstcollclick();
	ob.signup("nancytreesalinu@gmail.com","nancy@2004");
	ob.addtocart();
	ob.scrolldown();
	ob.loginveri();
	
}
}
}
