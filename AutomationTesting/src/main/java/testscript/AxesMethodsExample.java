package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

//Step1: Base class extends

public class AxesMethodsExample extends Base{
	
	public void Parent() //To locate Parent
	{
	 WebElement ax1=driver.findElement(By.xpath("//button[@id='button-one']//parent::form"));
	}
	public void Child()
	{
		WebElement ax2=driver.findElement(By.xpath("//div[@id='collapsibleNavbar']//child::ul"));
	}
	public void followingsibling()
	{
		WebElement ax3=driver.findElement(By.xpath("//button[@id='button-one']//following-sibling::div"));
		
	}
	public void following()
	{
		WebElement ax4=driver.findElement(By.xpath("//button[@id='button-two']//following::div[@class='my-2']"));
		WebElement ax5=driver.findElement(By.xpath("(//button[@id='button-one']//following::div[@class='my-2'])[1]"));
	}
	public void preceeding()
	{
		WebElement ax4=driver.findElement(By.xpath("//button[@id='button-two']//preceding::div[@class='my-2']"));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
