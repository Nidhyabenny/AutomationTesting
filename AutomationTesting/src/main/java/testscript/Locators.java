package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base {
	
	public void id()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		//Syntax to create WebElement: WebElement elementname=driver.findElement(By.locator("locatorvalue"));1
		//1.Inspect the button or textbox in DevTool, 2.Check value of ID attribute, 3.Confirm if it is UNIQUE(If its inside a script we can ignore)
		
		WebElement message=driver.findElement(By.id("single-input-field"));
		//We write: WebElement message and later message.sendKeys-->because sendKeys or click() etc are elelemnts of WebElements
		//We write driver.findElement --> becausefindElement is a element of WebDriver
		//message=is a variable name
		//By= This is a class
		//By.class or By.id or By.cssSelector or By.name or By.xpath etc ---> therefore its ClassName.methodname() 
																		//--->This is syntax of a Static Method
		//driver=WebDriver's reference variable
		message.sendKeys("Hello");    		//Input a text using method sendKeys
		WebElement message2=driver.findElement(By.id("button-one")); //Now we do next action -To click a button
		message2.click();      				//Click button using method click()
		WebElement input1=driver.findElement(By.id("value-a"));
		WebElement input2=driver.findElement(By.id("value-b"));
		WebElement buttonsum=driver.findElement(By.id("button-two"));
		
		input1.sendKeys("2");
		input2.sendKeys("3");
		buttonsum.click();
		
		WebElement checkbox1=driver.findElement(By.id("gridCheck"));
		WebElement check1=driver.findElement(By.id("check-box-one"));
		WebElement check2=driver.findElement(By.id("check-box-two"));
	}
	public void name()
	{
		WebElement datepicker=driver.findElement(By.name("daterange"));
		WebElement jquerystate=driver.findElement(By.name("states[]"));
	}
	public void classname()
	{
		WebElement enterdate=driver.findElement(By.className("form-control datepicker"));
		WebElement inputform_navbar=driver.findElement(By.className("collapse navbar-collapse"));
	}
	public void linkTexts()
	{
		//For LinkTexts-->copy the black font text --> that should be unique
		WebElement bootstrap=driver.findElement(By.linkText("Bootstrap Date Picker"));
		WebElement input1=driver.findElement(By.linkText("Two Input Fields"));
		WebElement input2=driver.findElement(By.linkText("Get First Selected"));
		
	}
	public void partialLinkTexts()
	{
		//For PartialLinkText--->we just need to copy any 1 word from the entire text
		//From earlier example-->instead of Bootstrap Date Picker-->we only search for Bootstrap Date--> That is Unique
		WebElement partial=driver.findElement(By.partialLinkText("Bootstrap Date"));
		WebElement partial2=driver.findElement(By.partialLinkText("Get First"));
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Locators loc=new Locators();
		loc.browserInitialization();  //Always call Parent Method first
		loc.id();
		

	}

}
