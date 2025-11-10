package com.pageopjectmanager;

import com.Utility.FileReader_Manager;
import com.pageobjectmodle.LaptapPurchaseInterfac;
import com.pageobjectmodle.Login_Page;

public class PageOpjectManager {
  
	private Login_Page logPage;
   private FileReader_Manager filereader;
   private static PageOpjectManager pageofmanager;
   private  LaptapPurchaseInterfac laptappurchaseinterfac;
  
   
   public LaptapPurchaseInterfac getLaptappurchaseinterfac() {
	   
	   if(laptappurchaseinterfac == null) {
		   laptappurchaseinterfac = new LaptapPurchaseInterfac();
	   }
	return laptappurchaseinterfac;
}
	
   
	
    public Login_Page getLogPage() {
		if( logPage == null) {
			logPage = new Login_Page();
		}
		return logPage;
	}
	public FileReader_Manager getFilereader() {
		if (filereader == null) {
			filereader = new FileReader_Manager();
		}
		return filereader;
	}
	public static  PageOpjectManager getPageofmanager() {
		if (pageofmanager == null) {
			pageofmanager = new PageOpjectManager();
		}
		return pageofmanager;
	}
	
}
