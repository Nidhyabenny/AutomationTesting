package testscript;

public class NavigationCommands extends Base{
	
	public void navigationCommands()
	{
		driver.navigate().to("https://www.flipkart.com");		//NavigationCommand1: navigate().to("String")
		driver.navigate().back();								//NavigationCommand2: navigate().back(void)- go back to parent
		driver.navigate().forward();							//NavigationCommand3: navigate().forward(void)1
		driver.navigate().refresh();							//NavigationCommand3: navigate().refresh
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NavigationCommands nc=new NavigationCommands();
		nc.browserInitialization();
		nc.navigationCommands();
		//nc.browserQuitAndClose();

	}

}
