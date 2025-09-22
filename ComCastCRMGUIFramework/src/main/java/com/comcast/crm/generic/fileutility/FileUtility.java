package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility
{
public String getDataFromProperties(String key) throws Throwable
{
	FileInputStream fis=new FileInputStream("./configAppData/common.properties");
	Properties p=new Properties();
	p.load(fis);
   String value = p.getProperty(key);
    return value;
}
}
