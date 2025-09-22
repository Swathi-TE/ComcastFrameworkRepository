package com.comcast.crm.generic.fileutility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility 
{
public String getDataFromJsonFile(String key) throws Throwable
{
	FileReader file=new FileReader("./configAppData/data.json");
	JSONParser jp=new JSONParser();
	Object ob = jp.parse(file);
	
	JSONObject jo=(JSONObject)ob;
	String value = jo.get(key).toString();
	return value;
}
}
