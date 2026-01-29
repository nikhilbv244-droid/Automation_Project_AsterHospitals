package base_Aster;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class Base_Aster {
public static WebDriver driver;
@BeforeTest
public void setUp()
{ driver = new ChromeDriver();
 driver.manage().window().maximize();
 driver.get("https://www.asterhospitals.in/");
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
}
