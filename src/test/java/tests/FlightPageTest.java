package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.FlightPage;
import pages.HomePage;

public class FlightPageTest extends BaseClass {
  @Test
  public void choose_flight() {
	  HomePage hp=new HomePage(driver);
	  hp.select_departure("Paris");
	  hp.select_destination("Rome");
	  hp.click_findFlight();
	  String expected_title="BlazeDemo - reserve";
	  Assert.assertEquals(expected_title, driver.getTitle());
	  FlightPage fp=new FlightPage(driver);
	  fp.click_choose_flight();
	  System.out.println(driver.getCurrentUrl());
	   String expected_url="https://blazedemo.com/purchase.php";
	  Assert.assertEquals(expected_url, driver.getCurrentUrl());
	  
	  
  }
}
