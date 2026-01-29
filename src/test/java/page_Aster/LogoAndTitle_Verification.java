package page_Aster;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LogoAndTitle_Verification {
@FindBy(xpath="/html/body/div[1]/header/nav/div/div[1]/div/a/img")
WebElement logo;

WebDriver driver;
public LogoAndTitle_Verification(WebDriver driver)
{this.driver= driver;
 PageFactory.initElements(driver,this);
}

public void verify_logo()
{
logo.click();
if(logo.isDisplayed())
	System.out.println("Logo is Diplayed");
else 
	System.out.println("Logo not displayed");
}

public void verify_title()
{ String Exp_title = "Top Multi Specialty Hospital in India | Aster Hospitals";
String Act_Title= driver.getTitle();
Assert.assertEquals(Act_Title,Exp_title);//(seertEquals(Actual,Real)) any datatype
}

}
