package org.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass1 {
	
 public static WebDriver driver;
	
   public static WebDriver browserLaunch(String browsername) {
	
    if(browsername.equalsIgnoreCase("chrome")) {
	   WebDriverManager.chromedriver().setup();
	   driver=new ChromeDriver();
   }
    else if(browsername.equalsIgnoreCase("firefox")) {
    	WebDriverManager.firefoxdriver().setup();
    	driver=new FirefoxDriver();
    }
    else if(browsername.equalsIgnoreCase("edge")) {
    	WebDriverManager.edgedriver().setup();
    	driver=new EdgeDriver();
    }
    return driver;  
           }
  public static WebDriver launchBrowser(String browsername) {
	  
	  switch(browsername) {
	  
	  case"chrome":
	     WebDriverManager.chromedriver().setup();
	     driver=new ChromeDriver();
	     break;
	     
	  case"firefox":
		  WebDriverManager.firefoxdriver().setup();
		  driver=new FirefoxDriver();
		  break;
	  }
	return driver;	
	
       }
  

	public static  void urlLanuch(String url) {
		driver.get(url);
		 driver.manage().window().maximize();
	}
	public static void implictWait(long secs) {
		driver.manage().timeouts().implicitlyWait(secs,TimeUnit.SECONDS);	
	}
	public static void sendKeys(WebElement e,String value) {
		 e.sendKeys(value);
	}
	public static void click(WebElement e) {
		e.click();
	} 
	public static void moveToElement(WebElement e) {
		Actions a=new Actions(driver);
		a.moveToElement(e).perform();
	}
      public static void dragAndDrop(WebElement e,WebElement e1) {
		Actions a=new Actions(driver);
		a.dragAndDrop(e, e1).perform();
	}
	public static void contextClick(WebElement e) {
		Actions a=new Actions(driver);
		a.contextClick(e).perform();
	}
	public static void doubleclick(WebElement e) {
		Actions a=new Actions(driver);
		a.clickAndHold(e).perform();

	}
	
	public static void release(WebElement e) {
		Actions a=new Actions(driver);
		a.release(e).perform();
}
	 public static String getText(WebElement e) {
	    String text = e.getText();
             return text;
	}
	 public static void selectByIndex(WebElement e,int index) {
		Select s=new Select(e);
       s.selectByIndex(index);
	}
	 public static void selectByValue(WebElement e,String value) {
		Select s=new Select(e);
          s.selectByValue(value);
	}
	 public static void selectByVisibleText(WebElement e,String value) {
		Select s=new Select(e);
         s.selectByVisibleText(value);
	}
	 public static boolean isMultiple(WebElement e) {
		 Select s=new Select(e);
		 boolean multiple = s.isMultiple();
		return multiple;
	}
     public static List<WebElement> getOptions(WebElement e){
    	 Select s=new Select(e);
    	 List<WebElement> options = s.getOptions();
       	return options;	   
   }
     public static void getFirstSelectedoptions(WebElement e) {
    	 Select s=new Select(e);
    	 WebElement first = s.getFirstSelectedOption();
	}
	public static void getAllSelectedoption(WebElement e) {
		Select s=new Select(e);
		List<WebElement> all = s.getAllSelectedOptions();	
	}
	public static void deselectByIntext(WebElement e,int index) {
		Select s=new Select(e);
		s.deselectByIndex(index);
	}
	public static void deselectByValue(WebElement e,String value) {
		Select s=new Select(e);
		s.deselectByValue(value);
	}
	public static void deselectByVisibleText(WebElement e,String value) {
		Select s=new Select(e);
		s.deselectByVisibleText(value);
	}
	public static void deselectAll(WebElement  e) {
		Select s=new Select(e);
		s.deselectAll();	
	}
	public static void frameIndex(int index) {
		driver.switchTo().frame(index);
	}
	public static void frameId(String value) {
		driver.switchTo().frame(value);
	}
	public static void frameWebElement(WebElement e) {
		driver.switchTo().frame(e);

	}
	public static void screenShot(String filename) throws IOException { 
		
		 TakesScreenshot tk=(TakesScreenshot)driver;
		File temp = tk.getScreenshotAs(OutputType.FILE);
		File src =new File(System.getProperty("user.dir")
				+"\\src\\test\\resources\\ScreenShot\\"+filename+System.currentTimeMillis()+".png");
		FileUtils.copyFile(temp, src);
	}
	public static void jsSendKeys(String value,WebElement e) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','"+value+"')",e);
		
	}
	public static String jsgetAttribute(WebElement e) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		String es= (String) js.executeScript("return arguments[0].getAttribute('value')",e);
		return es;
	}
	public static void jsClick(WebElement e) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", e);
	}
	public static void jsScrollDown(WebElement e)	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",e);
	}	
	public static void jsScrollUp(WebElement e)	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)",e);
	}
	public static void windowsSwitch() {
		String parentid = driver.getWindowHandle();
		Set<String> allid = driver.getWindowHandles();
		for(String eachid:allid) {	
			
			if(!parentid.equals(eachid)) {
				driver.switchTo().window(eachid);
			}
		}	
		
				
	}
	public static void navigationurl(String url) {
		driver.navigate().to(url);
	}
	public static void back() {
		driver.navigate().back();
	}
	public static void forward() {
		driver.navigate().refresh();
	}
	public static void refresh() {
		driver.navigate().refresh();
	}
	public String currentUrl() {
		return driver.getCurrentUrl();
		
	}
	
	public static String excelRead(String filename,String sheetname,int row,int cell) throws IOException {
	  
		
		File loc =new File(System.getProperty("user.dir")+
				"\\src\\test\\resources\\Excel\\"+filename+".xlsx");
		
		FileInputStream fs=new FileInputStream(loc);
	Workbook w=new XSSFWorkbook(fs);
	Sheet s = w.getSheet(sheetname);
	Row r = s.getRow(row);
	Cell c = r.getCell(cell);
	
	int type = c.getCellType();
	
	String value="";
	 
	if(type==1) {
		 value = c.getStringCellValue();
				
	}
	else {
		if(DateUtil.isCellDateFormatted(c)) {
			Date date = c.getDateCellValue();
			SimpleDateFormat sf=new SimpleDateFormat("dd-MM-yyyy");
			 value = sf.format(date);
				}
		else {
			double db = c.getNumericCellValue();
			long num=(long) db;
			 value = String.valueOf(num);
		}
	}
  return value;

	}
	
	
	// Get current page URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Get attribute value from an element
    public String getAttribute(WebElement element, String attributeName) {
        return element.getAttribute(attributeName);
	
	
	
	
}

}

