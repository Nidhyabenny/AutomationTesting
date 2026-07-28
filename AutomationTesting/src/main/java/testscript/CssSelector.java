package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CssSelector extends Base {
	
	public void tagAndId()
	{
		WebElement singleinput=driver.findElement(By.cssSelector("input#single-input-field"));
		WebElement showmessage=driver.findElement(By.cssSelector("button#button-one"));
		WebElement getfirstselected=driver.findElement(By.cssSelector("button#button-first")); //Select Input1 Page
		
	}
	public void tagAndClass()
	{
		WebElement datepicker = driver.findElement(By.cssSelector("input.form-control.datepicker"));
		WebElement check1=driver.findElement(By.cssSelector("div.my-2")); //CheckBox Demo Page
		WebElement check2=driver.findElement(By.cssSelector("section.clearfix")); //CheckBox Demo Page
		
	}
	public void tagAndAttributeValue()
	{
		WebElement enterdate=driver.findElement(By.cssSelector("input[id='single-input-field']"));
		WebElement showmessage2=driver.findElement(By.cssSelector("button[id='button-one']"));
		WebElement getfirstselected=driver.findElement(By.cssSelector("button[id='button-first']")); //Select Input Page
		
	}
	public void tagAndClassAttributeValue()
	{
		WebElement check3=driver.findElement(By.cssSelector("div.classname[class='my-2']")); //CheckBox Demo Page
		WebElement check2=driver.findElement(By.cssSelector("section.classname[class='clearfix']")); //CheckBox Demo Page
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

 /*Tag and Id(tag#id)
 * Tag and Class(tag.class)
 * Tag and Attribute(tag[attribute = value])
 * Tag, Class and Attribute(tag.class[attribute = value])
 */