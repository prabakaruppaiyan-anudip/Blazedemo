package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlightPage {
	WebDriver driver;
	public FlightPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//tbody/tr[3]/td[1]/input[1]")
	WebElement choose_flight;

	public void click_choose_flight()
	{
		choose_flight.click();
	}
	

}
