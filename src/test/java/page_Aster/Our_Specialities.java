package page_Aster;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Our_Specialities {
@FindBy(xpath="/html/body/div[1]/header/nav/div/div[3]/div/div/nav/div/ul/li[2]")
WebElement our_spec;

@FindBy(xpath="/html/body/div[1]/header/nav/div/div[3]/div/div/nav/div/ul/li[2]/div/div/div[1]/div[1]/div/div/div/div/div/div/div[2]/div/span/a")
WebElement ortho;

WebDriver driver;
public Our_Specialities(WebDriver driver)
{this.driver=driver;
PageFactory.initElements(driver,this);
}

public void specialities() throws InterruptedException
{ Thread.sleep(3000); 
Actions act = new Actions(driver);
act.moveToElement(our_spec).perform(); //hover
ortho.click();
Thread.sleep(2000);
}

}
