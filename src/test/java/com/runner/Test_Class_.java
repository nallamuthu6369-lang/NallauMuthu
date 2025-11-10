package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v115.page.Page;

import com.base.Base_Class_;

public class Test_Class_ extends Base_Class_ {
	
	public static void main(String[] args) {

		browserLaunch("chrome");
		waitForLOding();
		launchUrl("https://www.google.com");
		navigate("https://demoblaze.com/");
	//	navigateAction("back");
	//	navigateAction("forward");
	//	navigateAction("refresh");
		current_Page_Url();
		peag_Of_Title();
	     WebElement text = driver.findElement(By.id("nava"));
	     String gettext = gettext(text);
	     System.out.println(gettext);
//		WebElement attri = driver.findElement(By.id("nava"));
//		attribute_Text(attri, "id");
//		WebElement elementEnable = driver.findElement(By.cssSelector("#login2"));
//		isEnable(elementEnable);
//		WebElement displayed  = driver.findElement(By.id("signin2"));
//		isDisplayed(displayed);
//		WebElement click = driver.findElement(By.xpath("//a[text()='Log in']"));
//		click(click);
//		
//		WebElement inputpass = driver.findElement(By.cssSelector("#loginusername"));
//		pssInbut(inputpass, "muthuboy");
	//	close();
	}

}
