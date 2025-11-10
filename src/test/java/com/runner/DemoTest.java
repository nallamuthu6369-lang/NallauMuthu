package com.runner;

import java.io.IOException;

import com.base.Base_Class_;
import com.pageopjectmanager.PageOpjectManager;

public class DemoTest extends Base_Class_ {
    public static void main(String[] args) throws IOException, InterruptedException {
    	 browserLaunch(PageOpjectManager.getPageofmanager().getFilereader().getDataProperty("browser"));
    	 launchUrl(PageOpjectManager.getPageofmanager().getFilereader().getDataProperty("url"));
    	 PageOpjectManager.getPageofmanager().getLogPage().validLogin();
    	 PageOpjectManager.getPageofmanager().getLaptappurchaseinterfac().lapPurchase();
	}
}
