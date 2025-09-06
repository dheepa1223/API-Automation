package com.omrbranch.baseclass;
	import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

	public class BaseClass {
		WebDriver driver;
		Select select;
		JavascriptExecutor executor;
		
		RequestSpecification reqSpec;
		protected Response response;

		public void addHeaderApi(String key, String value) {
			reqSpec = RestAssured.given().header(key, value);
		}
		
		public void addHeader(String key, String value) {
		    if (reqSpec == null) {
		        reqSpec = RestAssured.given();
		    }
		    reqSpec.header(key, value);  // Appends to existing spec
		}
		
		public void addHeadersApi(Headers headers)
		{
			reqSpec = RestAssured.given().headers(headers);
		}
		
		public void addHeaders(Headers headers) {
		    if (reqSpec == null) {
		        reqSpec = RestAssured.given();
		    }
		    reqSpec.headers(headers);  // Appends headers to the existing spec
		}

		
		public void addBasicAuth(String userId, String password)
		{
			reqSpec = reqSpec.auth().preemptive().basic(userId, password);
		}

		public void addPayload(String body) {
			reqSpec = reqSpec.body(body);
		}
		
		public void addPayload(Object body) {
			reqSpec = reqSpec.body(body);
		}

		public Response addRequest(String type, String endpoint) {
			switch (type) {
			case "GET":
				response = reqSpec.get(endpoint);

				break;
			case "POST":
				response = reqSpec.post(endpoint);

				break;
			case "PUT":
				response = reqSpec.put(endpoint);

				break;
			case "PATCH":
				response = reqSpec.patch(endpoint);

				break;
			case "DELETE":
				response = reqSpec.delete(endpoint);

				break;

			default:
				break;
			}
			return response;
		}
		
		

		public int getStatusCode(Response response) {
			int statusCode = response.getStatusCode();
			return statusCode;
		}

		public String getResBodyAsString(Response response) {
			String asString = response.asString();
			return asString;
		}

		public String getResBodyAsPrettyString(Response response) {
			String asPrettyString = response.asPrettyString();
			return asPrettyString;
		}
		
		public void addMultiPartFormData(String key, String fileName)
		{
			reqSpec= reqSpec.multiPart(key, new File(System.getProperty("user.dir")+ "/Files/" + fileName));
		}
		
		
//*********************
		
		public void browserLaunch() {
			driver = new ChromeDriver();
		}

		public void enterApplnUrl(String url) {
			driver.get(url);
		}

		public void maximizeWindow() {
			driver.manage().window().maximize();
		}

		public void elementSendkeys(WebElement element, String data) {
			element.sendKeys(data);
		}

		

		public void elementClick(WebElement element) {
			visibilityOfElement(element);
			if (elementIsEnabled(element) && elementIsDisplayed(element)) {
				element.click();
			}
		}
		

		public String getApplnTitle() {
			String title = driver.getTitle();
			return title;
		}

		public WebElement findLocatorById(String attributeValue) {
			WebElement element = driver.findElement(By.id(attributeValue));
			return element;
		}

		public WebElement findLocatorByName(String attributeValue) {
			WebElement element = driver.findElement(By.name(attributeValue));
			return element;
		}

		public WebElement findLocatorByClassName(String attributeValue) {
			WebElement element = driver.findElement(By.className(attributeValue));
			return element;
		}

		public WebElement findLocatorByXpath(String exp) {
			WebElement element = driver.findElement(By.xpath(exp));
			return element;
		}

		public String getApplnUrl() {
			String currentUrl = driver.getCurrentUrl();
			return currentUrl;
		}

		public String elementGetText(WebElement element) {
			String text = element.getText();
			return text;
		}

		public String elementGetPropertyValue(WebElement element) {
			visibilityOfElement(element);
			String domProperty = null;
			if (elementIsDisplayed(element)) {
				domProperty = element.getDomProperty("value");
			}
			return domProperty;
		}

		// 1?
		public String elementGetPropertyValue(WebElement element, String attributeName) {
			visibilityOfElement(element);
			String domProperty = null;
			if(elementIsDisplayed(element))
			{
				 domProperty=element.getDomProperty(attributeName);
			}
			return domProperty;
		}

		public boolean elementIsDisplayed(WebElement element) {
			visibilityOfElement(element);
			boolean displayed = element.isDisplayed();
			return displayed;
		}

		public boolean elementIsEnabled(WebElement element) {
			visibilityOfElement(element);
			boolean enabled = element.isEnabled();
			return enabled;
		}

		public boolean elementIsSelected(WebElement element) {
			visibilityOfElement(element);
			boolean selected = element.isSelected();
			return selected;

		}
		public void visibilityOfElement(WebElement element) {
			WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(60));
			driverWait.until(ExpectedConditions.visibilityOf(element));
		}
		public void selectOptionByTextt(WebElement element, String text) {
			visibilityOfElement(element);
			select = new Select(element);
			select.selectByVisibleText(text);
		}
		
		public void selectOptionByText(WebElement element, String text) {
		    visibilityOfElement(element);  // Ensure this method exists and is correct
		    Select select = new Select(element);
		    select.selectByVisibleText(text);
		}
		public void selectOptionByValue(WebElement element, String value) {
			visibilityOfElement(element);
			new Select(element).selectByValue(value);
		}

		public void selectOptionByIndex(WebElement element, int index) {
			visibilityOfElement(element);
			new Select(element).selectByIndex(index);
		}


		
		
		public void deselectOptionByText(WebElement element, String text) {
			visibilityOfElement(element);
			select = new Select(element);
			select.deselectByVisibleText(text);
		}

		public void deselectOptionByValue(WebElement element, String value) {
			visibilityOfElement(element);
			new Select(element).deselectByValue(value);
		}

		public void deselectOptionByIndex(WebElement element, int index) 
		{	visibilityOfElement(element);
			new Select(element).deselectByIndex(index);
		}
		
		public void deSelectAll(WebElement element)
		{	visibilityOfElement(element);
			new Select(element).deselectAll();
		}
			
		public void closeWindow(WebDriver driver)
			{
				driver.close();
			}
		
		
		public void elementClick(JavascriptExecutor jsExecutor, WebElement element) 
		{
			if (element.isDisplayed() && element.isEnabled()) {
	        // Downcast WebDriver to JavaScriptExecutor
	        // Click the button using JavaScript
			jsExecutor.executeScript("arguments[0].click()", element);
		}
		}
		public void clearTextBoxValue(WebElement element, By locator)
		{
			WebElement textBox = driver.findElement(locator);
			textBox.clear();
		}
		public void switchChildWindow() {
		    String parentWindow = driver.getWindowHandle(); // Get the parent window handle
		    Set<String> allWindows = driver.getWindowHandles(); // Get all window handles

		    for (String window : allWindows) {
		        if (!window.equals(parentWindow)) { // Switch to the child window
		            driver.switchTo().window(window);
		            break;
		        }
		    }
		}
		 public void switchToChildWindow(String windowHandle) {
		        driver.switchTo().window(windowHandle);
		    }
		public void switchToFrameIndex(int index )
		{
			driver.switchTo().frame(index);
		}
		
		public void switchToFrameText(String text )
		{
			driver.switchTo().frame(text);
			
		}
		
		public WebElement frame (WebElement element, String text)
		{
			
			WebElement element1 = driver.findElement(By.id(text));
			driver.switchTo().frame(element);
			return element1;
		}
		
		public boolean elementIsMutiple(WebElement element) {
			  select = new Select(element);
			  return select.isMultiple();
		}
		
		public void implicitlyWait(int secs)
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
		}
		
		
		public WebElement explicitlyWait(By locator)
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return element;
		}
		
		public File takeScreenshot(TakesScreenshot ts, String text) throws IOException
		
		{
			File src = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(text));
			return src;
		}
		
		public void hoverOverElement(WebElement element)
		{
			Actions actions = new Actions(driver);
			actions.moveToElement(element).perform();
		}
		
		public void dragAndDrop(WebElement source, WebElement target)
		{
			Actions actions = new Actions(driver);
			actions.dragAndDrop(source,target).perform();
		}
		public void rightClickOperation(WebElement element)
		{
			if (element.isDisplayed() && element.isEnabled())
			{
			Actions actions= new Actions(driver);
			actions.contextClick(element).perform();
			}
		}
		
		public void doubleClickOperations(WebElement element)
		{
			if (element.isDisplayed() && element.isEnabled())
			{
			Actions actions = new Actions(driver);
			actions.doubleClick(element).perform();
			}
		}
		
		public void elementSendkeysJS(WebElement element, String data)
		{
			executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].setAttribute('value','" + data + "')", element);
		}
		
		public void elementSendkeys1(WebElement element, String data)
		{
			element.sendKeys(data);
		}
		
		public void elementSendkeysEnter(WebElement element, String data) {
			visibilityOfElement(element);

			if (elementIsEnabled(element) && elementIsDisplayed(element)) {
				element.sendKeys(data, Keys.ENTER);
			}
		}

		public void elementSendkeysData(WebElement element, String data) {
			visibilityOfElement(element);

			if (elementIsEnabled(element) && elementIsDisplayed(element)) {
				element.sendKeys(data);
			}
		}
		
//		public void pressEnter(WebElement element, String text)
//		{
//			element.sendKeys("value" + Keys.ENTER);
//		}
		
		public void navigate(String option, String url)
		{
			switch(option.toLowerCase())
					{
			case "to":
			driver.navigate().to(url);
			break;
			case "forward":
			driver.navigate().forward();
			break;
			case "back":
			driver.navigate().back();
			break;
			case "refresh":
			driver.navigate().refresh();
			break;
		}
		}
		
		public void scrollView(WebElement element)
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true)", element);
			js.executeScript("arguments[0].scrollIntoView(false)", element);
		}

		public File takeElementScreenshot(WebElement element, String filePath) throws IOException
		
		{
			
			File src = element.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(filePath));
			return src;
		}
		

		 public void handleAlert(boolean accept) {
		        Alert alert = driver.switchTo().alert();
		        if (accept) {
		            alert.accept();
		        } else {
		            alert.dismiss();
		        }
		    }
		 public List<String> getAllDropdownOptionsText(WebElement dropdownElement) {
		        Select select = new Select(dropdownElement);
		        List<WebElement> options = select.getOptions();
		        List<String> optionsText = new ArrayList<>();
		        for (int i = 0; i < options.size(); i++) {
		            optionsText.add(options.get(i).getText());
		        }
		        return optionsText;
		    }
		 
		 public List<String> getAllDropdownOptionsValue(WebElement dropdownElement) {
		        Select select = new Select(dropdownElement);
		        List<WebElement> options = select.getOptions();
		        List<String> optionsText = new ArrayList<>();
		        for (int i = 0; i < options.size(); i++) {
		            optionsText.add(options.get(i).getDomProperty("value"));
		        }
		        return optionsText;
		    }
		 
		 public String getFirstSelectedOptionText(WebElement dropdownElement) 
		 {
		        Select select = new Select(dropdownElement);
		        return select.getFirstSelectedOption().getText();
		 }
		 
		 public void createCellAndSetData(String sheetName, int rownum, int cellnum, String data) throws IOException 
			{
				File file = new File("C:\\Users\\dheep\\eclipse-workspace\\APIGroceryProject\\Excel\\TestDataGrocery.xlsx");
				
				Workbook workbook = new XSSFWorkbook();
				Sheet sheet = workbook.createSheet(sheetName);
				Row row = sheet.createRow(rownum);
				Cell cell = row.createCell(cellnum);
				cell.setCellValue(data);
				FileOutputStream fileOutputStream = new FileOutputStream(file);
				workbook.write(fileOutputStream);
			//	File file = new File("C:\\Users\\YourUsername\\Path\\To\\File.xlsx");
			}

			public void updateCellData(String sheetName, int rownum, int cellnum, String oldData, String newData)
					throws IOException {
				File file = new File("C:\\Users\\dheep\\eclipse-workspace\\APIGroceryProject\\Excel\\TestDataGrocery.xlsx");
				FileInputStream fileInputStream = new FileInputStream(file);
				Workbook workbook = new XSSFWorkbook(fileInputStream);
				Sheet sheet = workbook.getSheet(sheetName);
				Row row = sheet.getRow(rownum);
				Cell cell = row.getCell(cellnum);
				String value = cell.getStringCellValue();
				if (value.equals(oldData)) {
					cell.setCellValue(newData);
				}
				FileOutputStream fileOutputStream = new FileOutputStream(file);
				workbook.write(fileOutputStream);
			}

			public String getCellData(String sheetName, int rownum, int cellnum) throws IOException {
				String res = null;
				File file = new File("C:\\Users\\dheep\\eclipse-workspace\\APIGroceryProject\\Excel\\TestDataGrocery.xlsx");
				FileInputStream fileInputStream = new FileInputStream(file);
				Workbook workbook = new XSSFWorkbook(fileInputStream);
				Sheet sheet = workbook.getSheet(sheetName);
				Row row = sheet.getRow(rownum);
				Cell cell = row.getCell(cellnum);
				CellType type = cell.getCellType();
				switch (type) {
				case STRING:
					res = cell.getStringCellValue();

					break;
				case NUMERIC:
					if (DateUtil.isCellDateFormatted(cell)) 
					{
						Date dateCellValue = cell.getDateCellValue();
						SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yy");
						res = dateFormat.format(dateCellValue);
					} else {
						double numericCellValue = cell.getNumericCellValue();
						long round = Math.round(numericCellValue);
						if (round == numericCellValue) {
							res = String.valueOf(round);

						} else {
							res = String.valueOf(numericCellValue);

						}
					}

					break;

				default:
					break;
				}
				return res;

	}
			public String getProjectPath() {
				String path = System.getProperty("user.dir");
				return path;
			}

			public String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
				Properties properties = new Properties();
				properties.load(new FileInputStream(getProjectPath() + "src\\test\\resources\\config\\config.properties"));
				Object object = properties.getProperty(key);
				String value = (String) object;
				System.out.println(value);
				return value;
			}
			
			public static String getPropertyFile(String key) throws IOException 
			
			{
				File propFile = new File(System.getProperty("user.dir")+"/src/test/resources/config/config.properties");
				FileInputStream fis = new FileInputStream(propFile);
				Properties prop = new Properties();
				prop.load(fis);
				String property = prop.getProperty(key);
				System.out.println(property);
				return property;
			   
			}
			
	}


