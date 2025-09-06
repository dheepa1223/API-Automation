package com.omrbranch.pages;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.omrbranch.baseclass.BaseClass;

public class CreateFEandCancelPage extends BaseClass {
	WebDriver driver;
	Select select;
	JavascriptExecutor executor;
	String logtoken;
	String address_id;
	String address_idd;
	int stateId;
	int productId;
	int categoryId;
	int variationId;
	String cartId;
    int productitemNo;
	String scheduleStatus;
	String order_no;
	int orderID;
	int trackOrderStatus; 


public void createOrderId() throws IOException, InterruptedException
{
	
		browserLaunch();
		
		enterApplnUrl("https://www.omrbranch.com/");
		
		maximizeWindow();
		
		implicitlyWait(60);
		
		WebElement txtEmail = findLocatorById("email");
		
		elementSendkeys(txtEmail, getCellData("Login",1,0));
		
		WebElement txtPassword = findLocatorById("pass");
		
		elementSendkeys(txtPassword, getCellData("Login",1,1));

		
		WebElement btnLogin = findLocatorByXpath("//button[@value='login']");
		
		elementClick(btnLogin);

		WebElement txtSearch = findLocatorById("search");
		
		elementSendkeys(txtSearch, getCellData("Login", 1, 2));
		
		WebElement dropHapilo = findLocatorById("ui-id-2");
		elementClick(dropHapilo);
		
		WebElement btnnAdd = findLocatorByXpath("//a[@class='hover1 font16 fontsemibold colorWhite bgTheme px-4 py-1 radius50 dyna_btn addBtn-18']");
		elementClick(btnnAdd);
		WebElement btnAdd1 = findLocatorById("cart-24");
		elementClick(btnAdd1);
		
		Thread.sleep(2000);
		WebElement btnnCart =findLocatorByXpath("//a[text()=' Go To Cart ']");
		elementClick(btnnCart);
		
		
		WebElement addressPlusClick = findLocatorByXpath("//div[@class='diffAddres addAddress d-flex justify-content-center align-items-center mb-md-0 mb-2']");
		elementClick(addressPlusClick);
		
		WebElement selectAddType = findLocatorById("address_type");
		selectOptionByText(selectAddType, getCellData("Login",1,3));

		WebElement txtFirstName = findLocatorByName("first_name");
		elementSendkeys(txtFirstName, getCellData("Login",1,4) );
		

		WebElement txtLastName = findLocatorByName("last_name");
		elementSendkeys(txtLastName, getCellData("Login",1,5) );

		WebElement txtContact = findLocatorByName("mobile");
		elementSendkeys(txtContact, getCellData("Login",1,6) );

		WebElement txtHouseNo = findLocatorByName("apartment");
		elementSendkeys(txtHouseNo, getCellData("Login",1,7) );

		WebElement txtAddress = findLocatorByName("address");
		elementSendkeys(txtAddress, getCellData("Login",1,8) );
		WebElement country = findLocatorByName("country");
		selectOptionByText(country,getCellData("Login", 1,9));

		WebElement stateDD = findLocatorByName("state");
		selectOptionByText(stateDD,getCellData("Login", 1,10));
		
		WebElement stateDC = findLocatorByName("city");
		selectOptionByText(stateDC,getCellData("Login", 1,11));

		WebElement txtCode = findLocatorByName("zipcode");
		
		elementSendkeys(txtCode, getCellData("Login",1,12) );
		WebElement btnSave = findLocatorByXpath("//button[@class='saveAddress font18 fontSemiBold colorWhite bgTheme radius50 borderNone px-5 py-2 hover1']");
		elementClick(btnSave);
		Thread.sleep(2000);
		
		WebElement paymentType = findLocatorById("payment_type");
		selectOptionByText(paymentType, getCellData("Login", 1,13));

		WebElement cardType = findLocatorByXpath("//label[text()=' Visa ']");
		elementClick(cardType);

		WebElement cardNumber = findLocatorByName("card_no");
		elementSendkeys(cardNumber, getCellData("Login",1,14) );

		WebElement month = findLocatorById("month");
		selectOptionByText(month,getCellData("Login", 1,15).trim());

		WebElement year = findLocatorById("year");
		selectOptionByValue(year, getCellData("Login", 1,16));

		WebElement txtCvv = findLocatorByName("cvv");
		elementSendkeys(txtCvv, getCellData("Login",1,17) );

		WebElement btnOrder = findLocatorById("placeOrder");
		elementClick(btnOrder);
		Thread.sleep(2000);
		WebElement btnWelcome = findLocatorByXpath("//a[@class='icoTwitter mr-2 dropdown-toggle']");
		elementClick(btnWelcome);

		WebElement myAccount = findLocatorByXpath("//a[text()='My Account']");
		elementClick(myAccount);

		WebElement btnOrderplace = findLocatorByXpath("//a[text()='orders']");
		elementClick(btnOrderplace);

		Thread.sleep(2000);
		WebElement moreDetails = findLocatorByXpath("(//div[@class='editBtn my-3'])[1]");

		elementClick(moreDetails);

		WebElement orderStatus = findLocatorByXpath("//div[@class='orderStatus']");
		String extractedOrderStatus =orderStatus.getText();
		System.out.println(extractedOrderStatus);
		//createCellAndSetData("Login", 1,21,extractedOrderStatus);
		FileInputStream file = new FileInputStream("C:\\Users\\dheep\\eclipse-workspace\\APIGroceryProject\\Excel\\TestDataGrocery.xlsx");
		Workbook workbook = new XSSFWorkbook(file);
		Sheet sheet = workbook.getSheetAt(0); // First sheet

		// Get the desired row (1 for second row) and column (22 for 23rd column)
		Row row = sheet.getRow(1);  // Row 1 in the sheet (second row, index starts from 0)
		if (row == null) {
		    row = sheet.createRow(1);  // Create row if it doesn't exist
		}

		
		Cell cell = row.createCell(18);  
		cell.setCellValue(extractedOrderStatus);

		// Save the changes back to Excel file
		FileOutputStream outFile = new FileOutputStream("C:\\Users\\dheep\\eclipse-workspace\\APIGroceryProject\\Excel\\TestDataGrocery.xlsx");
		workbook.write(outFile);

      }



}
