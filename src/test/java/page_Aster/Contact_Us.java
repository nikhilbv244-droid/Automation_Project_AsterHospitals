package page_Aster;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Contact_Us {
@FindBy(xpath="/html/body/div[1]/header/section/div/div[2]/nav/ul/li[3]/a")
WebElement contact;	

@FindBy(id="First_Name")
WebElement First_name;

@FindBy(id="Email")
WebElement Email;

@FindBy(id="Last_Name")
WebElement Last_name;

@FindBy(id="Phone")
WebElement Phone;

@FindBy(id="Description")
WebElement Remarks;

WebDriver driver;
public Contact_Us(WebDriver driver)
{ this.driver=driver;
  PageFactory.initElements(driver,this);
}

//7. Go to contact page and use data driven- refresh the page after inputting data, don't click submit
public void contact_us(String first_name,String email,String last_name,String phone,String remarks) throws IOException, InterruptedException
{ contact.click();
  
First_name.clear();                       //First Name field
First_name.sendKeys(first_name);

Email.clear();                             //Email
Email.sendKeys(email);

Last_name.clear();                         //Last name
Last_name.sendKeys(last_name);
                                 
Phone.clear();                            //Phone field
Phone.sendKeys(phone);
  
Remarks.clear();                       //Remarks field
Remarks.sendKeys(remarks);
 
WebElement dropdown = driver.findElement(By.id("LEADCF40"));          //Hospital dropdown
Select se=new Select(dropdown);
se.selectByValue("Aster MIMS Calicut");

WebElement tick = driver.findElement(By.name("privacy_policy"));//Tick box
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
wait.until(ExpectedConditions.elementToBeClickable(tick));
tick.click();

Thread.sleep(3000);

}

}