package testscript;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;  //WebDriver is an interface
import org.openqa.selenium.chrome.ChromeDriver;  //ChromeDriver is a class
//To import them first import Selenium1 JARS in Library

public class Base {
	public WebDriver driver;    // Step2.3: To change WebDriver driver=new ChromeDriver();   this to  driver=new ChromeDriver();
								//This is to make driver variable GLOBAL; Earlier it was locally declared
	
	
	public void browserInitialization()
	{
		//WebDriver driver=new ChromeDriver();          // Launch browser
		driver=new ChromeDriver();
        //driver.get("https://www.google.com");         //Open URL .get(parameter)
        driver.get("https://selenium.qabible.in/"); 
        driver.manage().window().maximize();			//To maximize screen .manage().window().maximize();


        //driver.quit();      					        //Close Browser //.quit() ---> to close all methods 
        //driver.close();												//.close() To close only parent window
		
	}
	public void browserQuitAndClose()                   //Specific method to close.
	{
		driver.quit();  
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Base base=new Base(); 				//Give classname as objectname
		base.browserInitialization();     //Step1: We created a instance method and called it using object

	}

}
//When we run for first time: JDK Adoptium Pop-Up appears. Allow and run. 
//Because Selenium Manager- feature in Selenium 4 needs permission
