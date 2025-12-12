package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class LinkValidation {
	
	String url="https://www.google.com/";
	
	@Test
	public void linkvalidtn() throws Exception
	{
		
//		Response codes
		
//		200-OK
//		201-Created
//		400-Bad request
//		404-Not found
		
		
		
		URI ob=new URI(url);
		URL link=ob.toURL();
		HttpURLConnection con=(HttpURLConnection)link.openConnection();
		
		int respcode=con.getResponseCode();
		
		System.out.println("Response code : " + respcode);
		
	}

}
