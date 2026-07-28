package testscript;

public class BrowserCommands extends Base{          //Step2.1 : Add extends Base 

	public void browserCommandsMethods()
	{
		String title = driver.getTitle();             			//Browser Command 1: Get title .getTitle()
        System.out.println("Page Title: " + title);
        
        
        String url=driver.getCurrentUrl();
        System.out.println("Current URL: "+url);				//Browser Command 2: .getCurrentUrl
        
        
        String pagesource=driver.getPageSource();
        System.out.println("Current URL: "+pagesource);			//Browser Command 3: .getPageSource
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			BrowserCommands bc=new BrowserCommands();
			bc.browserInitialization();     					//Step2.2: First we should call Parent class method, only then remaining methods
			bc.browserCommandsMethods();						

			
		}

	}
	


