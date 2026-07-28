package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class RadioButtonHandling extends Base{
	public void radioButton()
	{
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement female=driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
		female.click();
		
	}
	public void radioButtonHandling()
	{
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement female=driver.findElement(By.xpath("//input[@id='inlineRadio2']"));
		if(female.isSelected()) {
			System.out.println("Female Radio Button already Selected");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RadioButtonHandling rbh=new RadioButtonHandling();
		rbh.browserInitialization();
		rbh.radioButton();
		//rbh.browserQuitAndClose();

	}

}
//isEnabled