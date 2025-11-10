package com.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

public class FileReader_Manager {
    private static FileInputStream fileinputstream;
   private static Properties property;
   
   private static void setProperty()  {
	   File file = new File("E:\\muthu\\Maven_New_Project\\src\\main\\resources\\TestData.properties");
	   try {
		    fileinputstream = new FileInputStream(file);
		    property = new Properties();
		    property.load(fileinputstream);
	} catch (FileNotFoundException e) {
		Assert.fail("ERROR: OCCURE DURING FILE LODING");
	}catch (Exception e) {
		Assert.fail("ERROR:OCCURE DURING FILE READING");
	}
}
   public static String getDataProperty(String Datavalue) {
   setProperty();
    String data = property.getProperty(Datavalue);
	return data;
}
   public static void main(String[] args) {
	System.out.println(getDataProperty("url"));
}
}
