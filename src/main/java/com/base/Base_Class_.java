package com.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;


public abstract class Base_Class_ {
	   public static WebDriver driver;
	protected static WebDriver browserLaunch(String browsername) {
		try {
			if (browsername.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}else if (browsername.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}else if (browsername.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
		} catch (Exception e) {
			Assert.fail("ERROR:IN BROWSERLAUNCH");
		}
		
		driver.manage().window().maximize();
		return driver;	
	}
	protected static void launchUrl(String url) {
       try {
    	   driver.get(url);
		
	} catch (Exception e) {
     Assert.fail("ARROR: IN OPNING URL");
	}
	}
	protected static void navigate(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
			Assert.fail("ERROR:IN NAVIGATION");
		}
	}
	protected static void navigateAction(String action) {
		try {
			if (action.equalsIgnoreCase("back")) {
				driver.navigate().back();
			}else if (action.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
			}
			else if (action.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("ERROR:IN ACTION ");
		}
	}
	protected static void pssInbut(WebElement element, String value) {
		try {
			
		element.sendKeys(value);
		} catch (Exception e) {
      Assert.fail("ERROR: IN VALUE PASSING");
		}
	}
	
	protected static void click(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
        Assert.fail("ERROR: IN CLICK ELEMENT");
}
	}
	protected static void close() {
    try {
	    driver.close();	
	} catch (Exception e) {
      Assert.fail("ERROR: OCCURS IN  CLOSEING");
	}
	}
	protected static void waitForLOding() {
       try {
    	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	} catch (Exception e) {
		Assert.fail("ERROR: OCCURS IN IMPLICIT WAIT");

	}
	}
	protected static void isEnable(WebElement element) {
        try {
			boolean enabled = element.isEnabled();
			if (enabled) {
				System.out.println("is enable");
			}else {
				System.out.println("is not enable");
			}
		} catch (Exception e) {
			Assert.fail("ERROR:OCCURS IN IS ENABLE");
		}
	}
	protected static void isDisplayed(WebElement element) {
   try {
      	boolean displayed = element.isDisplayed();
      	if (displayed) {
			System.out.println("is displayed");
		}else {
			System.out.println("is not displayed");
		}
} catch (Exception e) {
	Assert.fail("ERROR:OCCURS IN IS DISPLAYED");
}
	}
	protected static void peag_Of_Title() {
       try {
        String title = driver.getTitle();
        System.out.println(title);
	} catch (Exception e) {
		Assert.fail("ERROR:OCCURS IN GET TITLE");
	}
	}
	protected static void current_Page_Url() {
      try {
          String  currenturl = driver.getCurrentUrl();	
          System.out.println(currenturl);
	} catch (Exception e) {
		Assert.fail("ERROR:OCCURS IN CURRENT URL");
	}
	}
	 protected static void attribute_Text(WebElement element,String attributename) {
      try {
       	  String attribute = element.getAttribute(attributename);
       	  System.out.println(attribute);
	} catch (Exception e) {
		Assert.fail("ERROR:OCCURS IN GET ATTTRIBUTE");
	}
	}
	 protected static  void scrrenShot(String filename) throws IOException{
		 try {
			 Date date=new Date();
				String replace = date.toString().replace(" ","").replace(":","");
				File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(src, new File(".//screenshot"+ filename + replace +".png"));
				
			  
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING SCREENSHOT PROCESS");
}
		 }
	 protected static String gettext(WebElement element) {
		    try {
		    	System.out.println();
		        return element.getText();
		       
		    } catch (Exception e) {
		        Assert.fail("ERROR: Unable to get text from element. Exception: " + e.getMessage());
		        return null; // required after fail()
		    }
		    
		    
		    
		    
		}
		    
		
	
	 protected static void handlealert(String action) {
		 try {
		 Alert alert = driver.switchTo().alert();
		 if (action.equalsIgnoreCase("accept")) {
			 alert.accept();
		}else if (action.equalsIgnoreCase("dismiss")) {
			alert.dismiss();
		}else {
			System.out.println("Alert text" + alert.getText());
		}
		 }catch (Exception e) {
			 Assert.fail("ERROR: OCCURE DURING ALERT");
		}
			
		}
	 }
	 

