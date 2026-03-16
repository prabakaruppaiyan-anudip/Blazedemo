package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.FlightPage;
import pages.HomePage;
import pages.PurchaseFlightPage;

public class BlazeDemoEndToEndTest extends BaseClass {
  @Test(priority=0)
  public void find_flight() {
	  HomePage hp=new HomePage(driver);
	  hp.select_departure("Paris");
	  hp.select_destination("Rome");
	  hp.click_findFlight();
  }
  @Test(priority=1)
  public void verify_findFlight()
  {
      String expected_title="BlazeDemo - reserve";
	  Assert.assertEquals(expected_title, driver.getTitle());
  }
  @Test(priority=2)
  public void chooseFlight()
  {
	  FlightPage fp=new FlightPage(driver);
	  fp.click_choose_flight();
  }
  @Test(priority=3)
  public void verify_purchasePage()
  {
	   String expected_url="https://blazedemo.com/purchase.php";
	  Assert.assertEquals(expected_url, driver.getCurrentUrl());
  }
  @Test(priority=4)
  public void purchaseFlight()
  {
	  PurchaseFlightPage pf=new PurchaseFlightPage(driver);
	  pf.input_firstname("Praba");
	  pf.input_address("Shakthi Castle");
	  pf.input_city("Bangalore");
	  pf.input_state("Karnataka");
	  pf.input_zipcode("123456");
	  pf.input_cardType("Visa");
	  pf.input_card_number("1234567887654321");
	  pf.input_month("11");
	  pf.input_year("2029");
	  pf.input_name_oncard("Praba K");
	  pf.purchase_flight();
  }
  @Test(priority=5)
  public void confirm_purchase()
  {
	  String expected_title="BlazeDemo Confirmation";
	  Assert.assertEquals(expected_title, driver.getTitle());
  }
}
