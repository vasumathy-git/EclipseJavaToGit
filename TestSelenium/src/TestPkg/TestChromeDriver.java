package TestPkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TestChromeDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\BrowserDrivers\\chromedriver.exe");
		ChromeDriver cd = new ChromeDriver();
		cd.get("http://www.google.com");
		
	}

}
