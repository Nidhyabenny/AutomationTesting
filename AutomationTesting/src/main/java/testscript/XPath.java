package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class XPath extends Base{
	public void relativeXPath()
	{
		//Syntax: //Tagname[@Attribute='Value'];
		WebElement showmessage=driver.findElement(By.xpath("//button[@id='button-two']"));
	}
	
	public void test()  //method of xpath
	{
		//syntax: //tagname[text()='Write text'];
		WebElement textof=driver.findElement(By.xpath("//button[text()='Get Total']"));
	}
	public void contains()  //another method of xpath
	{
		//Syntax - 1. //tagname[contains(@attribute,'value')];
		WebElement message2=driver.findElement(By.xpath("//input[contains(@id,'single-input-field')]"));
		//Syntax - 2. //tagname[contains(text(),'value')];
		WebElement message3=driver.findElement(By.xpath("//div[contains(text(),'ur Message :')]"));
		//Here the text had space in front and in end. 
		//In that case remove first few characters and  space from beginning ONLY. Dont remove anything from end
		//It was "  Your Message" we made it "ur Message"
		
	}
	
	public void startswith()
	{
		//Syntax of startswith: //TagName[starts-with(@attribute,'value')]
		//Syntax of startswith: //TagName[starts-with(text(),'value')]
		WebElement input=driver.findElement(By.xpath("//input[starts-with(@id,'single-input')]"));
		WebElement input2=driver.findElement(By.xpath("//button[starts-with(text(),'Show Message')] "));
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
/* Absolute Xpath
1. Starts from the root node (html)
2. Shows the complete the path from the begining to the element
3. Begins with single slash
Example
/html/body/section/div/div/div[2]/div[2]/div/div[2]/form/button

Disadvantages
1. Very long
2. Break easily if stage structure changes


Relative Xpath
1. Starts from anywhere in the dom
2. Begins with doble slash
3. More flexible and commonly used in Selenium

Advantages
1. Short
2. Stable
3. Mostly used in automation*/