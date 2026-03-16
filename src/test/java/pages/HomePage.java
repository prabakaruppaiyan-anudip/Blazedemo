package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//select[@name='fromPort']")
	WebElement departure;
	@FindBy(xpath="//select[@name='toPort']")
	WebElement destination;
	@FindBy(xpath="//input[@value='Find Flights']")
	WebElement findFlights;
	
	public boolean isVisible()
	{
	  if(departure.isDisplayed()&& departure.isEnabled())
		  return true;
	  else
		  return false;
	}
	public void select_departure(String city)
	{
		Select s=new Select(departure);
		s.selectByVisibleText(city);
		
	}
	public void select_destination(String city)
	{
		Select s=new Select(destination);
		s.selectByVisibleText(city);
		
	}
	public void click_findFlight()
	{
		findFlights.click();
	}

}
