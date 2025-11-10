package com.pageobjectmodle;


import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.InterfaceElements.SearchAndBrowsInterfaceElement;
import com.base.Base_Class_;

public class LaptapPurchaseInterfac extends Base_Class_ implements SearchAndBrowsInterfaceElement {
   @FindBy(id = laptap_id)
   private WebElement laptap;
   
   @FindBy(xpath = laptapname_xpath)
   private WebElement laptapname;
   
   @FindBy(xpath = addcart_xpath)
   private WebElement addcart;
   
  // @FindBy(css = cart_css)
  // private WebElement cart;
   
   
   public LaptapPurchaseInterfac() {
	   PageFactory.initElements(driver, this);
}
   public  void lapPurchase() throws InterruptedException, IOException {
	   waitForLOding();
	   click(laptap);
	   waitForLOding();
	   click(laptapname);
	   waitForLOding();
	   click(addcart);
	  Thread.sleep(3000);
	 handlealert("getText");
	  handlealert("accept");
	  waitForLOding();
	  scrrenShot("addcart");
	   
	 
}

  
}
