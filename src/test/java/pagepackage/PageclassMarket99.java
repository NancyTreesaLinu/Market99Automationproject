package pagepackage;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PageclassMarket99 {
	 
	 WebDriver driver;
	 
	 @FindBy(xpath="//*[@id=\"NavStandard\"]/div[5]/div[1]/a")
	 WebElement loginmain;
		
		@FindBy(xpath="//*[@id=\"CustomerEmail\"]")
		WebElement email;
		
		@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
		WebElement pass;
		
		@FindBy(xpath="//*[@id=\"CustomerLogin\"]/button")
		WebElement signin;
		
		@FindBy(xpath="//*[@id=\"NavStandard\"]/div[3]/div[6]/a")
		WebElement collection;
		
		@FindBy(xpath="//*[@id=\"dropdown-0921c7fb83021bbc73bae506c45108af\"]/div/div/a[4]/span")
		WebElement Homeaccessories;
		
		@FindBy(xpath="//*[@id=\"AddToCart--template--16361892085930__main\"]/span")
		WebElement Addtocart;
		
		public PageclassMarket99(WebDriver driver)
		{
			this.driver=driver;		
			PageFactory.initElements(driver, this);
			}
		public void titleVeri()
		{
			String exp="Market 99 Store Online Shopping";
			String act=driver.getTitle();
			System.out.println(act);
			Assert.assertEquals(act, exp);
		}
         public void loginmain()
         {
        	 loginmain.click();
         }
        public void signup(String emal,String passwrd) 
        {
        	email.sendKeys(emal);
        	pass.sendKeys(passwrd);
        }
        public void loginveri()
        {
        	String exp="https://market99.com/account/register";
        	String act=driver.getCurrentUrl();
        	System.out.println(act);
        	Assert.assertEquals(act, exp);
        }
           public void collection()
           {
        	   Actions act=new Actions(driver);
        	   act.moveToElement(collection);
        	   collection.click();
           }
        public void firstcollclick()
        {
        	Homeaccessories.click();
        }
      public void addtocart()
      {
    	  Addtocart.click();
      }
        public void moveback()
        {
        	driver.navigate().back();
    		driver.navigate().back();
    		driver.navigate().back();
    		driver.navigate().back();
        }
         public void movecoll()
         {
        	 Actions act =new Actions(driver);
        	 act.moveToElement(collection).perform();
         }
         public void scrolldown()
     	{
     		JavascriptExecutor
     		js=(JavascriptExecutor)driver;
     		js.executeScript("window.scrollBy(0,500)","");
     	}
         public void screenshot() throws Exception {
     		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
     			File screenshotsem=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
     			FileHandler.copy(screenshotsem, new File("/.Screenshot/screenshotsem.png"));
     	}
}



