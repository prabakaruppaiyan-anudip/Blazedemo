package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.FlightPage;
import pages.HomePage;
import pages.PurchaseFlightPage;

public class PurchaseFlightTest extends BaseClass {
  @Test
  public void f() {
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
}
