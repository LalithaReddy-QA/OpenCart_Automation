package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SpecialOfferPage extends BasePage {

	public SpecialOfferPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement txtSearch_SPl;
	
	@FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
	WebElement btnSearch_Spl;
	
	@FindBy(xpath = "//span[normalize-space()='Add to Cart']")
	WebElement btnAddToCart_Spl;
	
	public void enterSearchText(String searchText) {
		txtSearch_SPl.sendKeys(searchText);
	}
	
	public void clickSearchButton() {
		btnSearch_Spl.click();
	}
	
	public void clickAddToCartButton() {
		btnAddToCart_Spl.click();
	}

}
