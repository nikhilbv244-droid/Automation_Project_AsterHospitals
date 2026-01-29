package test_Aster;

import java.io.IOException;
import org.testng.annotations.Test;

import base_Aster.Base_Aster;
import page_Aster.Book_Appointment;
import page_Aster.Chatbot;
import page_Aster.Contact_Us;
import page_Aster.LogoAndTitle_Verification;
import page_Aster.Our_Specialities;
import page_Aster.Search_Dental;
import utility_Aster.Utility;

public class Test_Aster extends Base_Aster {
@Test 
public void testLogin() throws InterruptedException, IOException
 {LogoAndTitle_Verification ltv=new LogoAndTitle_Verification(driver);
 ltv.verify_logo();
 ltv.verify_title();
 
 Search_Dental dental=new Search_Dental(driver);
 dental.search_dental("Dentistry");
 
 Book_Appointment book=new Book_Appointment(driver);
 book.book_Appointment("22-02-2026","Raju","Gopala Krishnan","7982011965");
 
 Chatbot chat=new Chatbot(driver);
 chat.scroll_homepage_chatbot();
 
 Our_Specialities spec=new Our_Specialities(driver);
 spec.specialities();
 
 Contact_Us cont=new Contact_Us(driver);
 String xlPath="src/test/resources/Aster_contactUs.xlsx";
 String sheetName="Sheet1";
 Utility.getRowCount(xlPath,sheetName);
 int rowCount=Utility.getRowCount(xlPath,sheetName);
 for(int i=1;i<=rowCount;i++)
  {String first_name = Utility.getCellValue(xlPath,sheetName,i,0);
   String email = Utility.getCellValue(xlPath,sheetName,i,1);
   String last_name = Utility.getCellValue(xlPath,sheetName,i,2); 
   String phone = Utility.getCellValue(xlPath,sheetName,i,3);
   String Remarks = Utility.getCellValue(xlPath,sheetName,i,4);

   cont.contact_us(first_name,email,last_name,phone,Remarks);
  
  }
 }
}
