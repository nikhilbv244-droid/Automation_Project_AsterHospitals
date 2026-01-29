package page_Aster;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Chatbot {
	
@FindBy(id="engtLauncherIcon")	
WebElement chatbot;

WebDriver driver;
public Chatbot(WebDriver driver)
{ this.driver=driver;
  PageFactory.initElements(driver,this);
}

public void scroll_homepage_chatbot() throws InterruptedException {
	
	  Thread.sleep(2000);

	 //Click on the chatbot
	    chatbot.click();

	    //click on first chatbot option i.e English, then Find Our Hospitals then select Kerala and close
	    Thread.sleep(2000);
	    JavascriptExecutor js = (JavascriptExecutor) driver; //typecasting
	    js.executeScript("window.scrollTo(0,0)", ""); 
	 
	    Thread.sleep(4000);
	    //In the chatbot select English
	driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div[3]/div[1]/div/div[1]/div[1]/span/div/button[1]")).click();
	Thread.sleep(2000);

	//Select Find our Hospitals
	driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div[3]/div[1]/div/div[1]/div[4]/span/div/button[2]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("/html/body/section/div/div[1]/div[1]/div[1]/div[1]/div[3]/div")).click(); //close option
	}

}
