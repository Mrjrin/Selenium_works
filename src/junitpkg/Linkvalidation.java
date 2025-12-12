package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Linkvalidation 
{
	String url="https://www.google.com/?zx=1762406718169&no_sw_cr=1";
	

	@Test
	public void linktest() throws Exception 
	{
		URI ob=new URI(url); //verify the text is in link format
		URL link=ob.toURL(); //convert the uri into url
		HttpURLConnection con=(HttpURLConnection)link.openConnection(); //used to send request and get response
		
		int respcode=con.getResponseCode();
		System.out.println("Response code:"+respcode);
	}
	
}
