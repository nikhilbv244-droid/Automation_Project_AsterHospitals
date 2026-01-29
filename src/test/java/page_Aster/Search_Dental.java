package page_Aster;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Search_Dental {
@FindBy(xpath="html/body/div[1]/header/section/div/div[2]/nav/ul/li[5]/a")
WebElement search;

WebDriver driver;
public Search_Dental(WebDriver driver)
{this.driver=driver;
 PageFactory.initElements(driver,this);
}

public void search_dental(String Dentistry) throws InterruptedException
{Thread.sleep(2000);
 search.click();
 Thread.sleep(4000);
 driver.findElement(By.xpath("/html/body/div[1]/div[4]/main/div/div/div[2]/div[2]/div/form/div[1]/input")).sendKeys(Dentistry);
 Actions act=new Actions(driver);
 act.sendKeys(Keys.ENTER).perform(); //hitting the enter key
}

}
