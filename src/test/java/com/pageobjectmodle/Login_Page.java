package com.pageobjectmodle;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.InterfaceElements.Login_Page_Interface;
import com.base.Base_Class_;
import com.pageopjectmanager.PageOpjectManager;

import net.bytebuddy.asm.Advice.This;

public class Login_Page extends Base_Class_ implements Login_Page_Interface{
  @FindBy(id = login_id )
  private WebElement login;
  
  @FindBy(xpath = username_xpath)
  private WebElement username;
  
  @FindBy(css =password_css )
  private WebElement password;
  
  @FindBy(xpath = signin_xpath )
  private WebElement singin;
  
   public Login_Page() {
    PageFactory.initElements(driver, this);
   }
   
   public void validLogin() throws IOException, InterruptedException {
		waitForLOding();
	   click(login);
	   pssInbut(username,PageOpjectManager.getPageofmanager().getFilereader().getDataProperty("username"));
	   waitForLOding();
	   pssInbut(password,PageOpjectManager.getPageofmanager().getFilereader().getDataProperty("password"));
	   click(singin);
	Thread.sleep(3000);
	   scrrenShot("loginpage");
	   
   }
}
