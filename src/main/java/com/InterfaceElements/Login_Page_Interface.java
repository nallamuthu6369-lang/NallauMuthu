package com.InterfaceElements;

public interface Login_Page_Interface {
      
	String login_id = "login2";
	
	String username_xpath = "(//input[@type='text'])[4]";
	
	String password_css = "#loginpassword";
	
	String signin_xpath ="//button[text()='Log in']";
}
