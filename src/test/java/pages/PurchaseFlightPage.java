package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PurchaseFlightPage {
	WebDriver driver;
	public PurchaseFlightPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="inputName")
	WebElement first_name;
	@FindBy(id="address")
	WebElement addr;
	@FindBy(id="city")
	WebElement city;
	@FindBy(id="state")
	WebElement state;
	@FindBy(id="zipCode")
	WebElement zipcode;
	@FindBy(id="cardType")
	WebElement card_type;
	@FindBy(id="creditCardNumber")
	WebElement card_number;
	@FindBy(id="creditCardMonth")
	WebElement month;
	@FindBy(id="creditCardYear")
	WebElement year;
	@FindBy(id="nameOnCard")
	WebElement name_oncard;
	@FindBy(xpath="/html/body/div[2]/form/div[11]/div/input")
	WebElement purchase_flight;
	
	public void input_firstname(String s)
	{
		first_name.sendKeys(s);
	}
	public void input_address(String a)
	{
		addr.sendKeys(a);
	}
	public void input_city(String c)
	{
		city.sendKeys(c);
	}
	public void input_state(String s)
	{
		state.sendKeys(s);
	}
	public void input_zipcode(String s)
	{
		zipcode.sendKeys(s);
	}
	public void input_cardType(String s)
	{
		Select cardType=new Select(card_type);
		cardType.selectByVisibleText(s);
	}
	public void input_card_number(String s)
	{
		card_number.sendKeys(s);
	}
	public void input_month(String s)
	{
		month.sendKeys(s);
	}
	public void input_year(String s)
	{
		year.sendKeys(s);
	}
	public void input_name_oncard(String s)
	{
		name_oncard.sendKeys(s);
	}
	public void purchase_flight()
	{
		purchase_flight.click();
}
	
	

}
