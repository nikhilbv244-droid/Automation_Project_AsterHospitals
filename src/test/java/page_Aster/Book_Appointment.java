package page_Aster;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Book_Appointment {
 @FindBy(xpath="/html/body/div[1]/header/nav/div/div[3]/div/div/nav/div/ul/li[3]/a")
 WebElement book_appoi;
 
 @FindBy(name="hospital")
 WebElement drop;
 
 @FindBy(id="edit-submit")
 WebElement conti;
 
 @FindBy(xpath="/html/body/div[1]/div[5]/main/div/div/div[2]/div/div/div[2]/div/div[1]/div/div[2]/div[3]/div/a")
 WebElement book_doc;
 
 @FindBy(id="edit-appointment-date")
 WebElement date;

 @FindBy(id="edit-title")
 WebElement title;
 
 @FindBy(name="first_name")
 WebElement first_name1;
 
 @FindBy(name="last_name")
 WebElement last_name1;
 
 @FindBy(name="mobile_number")
 WebElement mob;
 
 @FindBy(name="privacy_policy")
 WebElement tick;
 
 
 WebDriver driver;
 public Book_Appointment(WebDriver driver)
 {this.driver=driver;
  PageFactory.initElements(driver,this);
 }

  public void book_Appointment(String Date,String fname,String lname,String phone) throws InterruptedException
  {
	//book an appointment option in navigation menu
	  book_appoi.click();
	  
	  Thread.sleep(2000);
	  //Click on the hospital menu
	  Select select=new Select(drop);
	  select.selectByVisibleText("Aster Medcity, Kochi");
	  //click on Continue button
	  conti.click();

	  //Select the doctor
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.titleContains("Doctors at Aster Medcity Kochi"));
	  book_doc.click();
	  JavascriptExecutor js=(JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy(0,100)","");
	  //Fill the details manually
	   fill_details(Date,fname,lname,phone);
	}

	    private void fill_details(String Date,String fname,String lname,String phone) throws InterruptedException {
		  //DatePicker
	      Thread.sleep(3000);

		  date.sendKeys(Date);                         //Date
		  
		  Select select= new Select(title);           //Title(Mr/Mrs)
		  select.selectByValue("Mr");
		  
		  first_name1.sendKeys(fname);              //First Name
		  
		  last_name1.sendKeys(lname);            //Last Name
		     
		  mob.sendKeys(phone);                   //mobile number 
		                               
	      tick.click();                             //checkbox 	
	    }
}
