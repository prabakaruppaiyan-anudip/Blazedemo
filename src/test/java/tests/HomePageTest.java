package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;

public class HomePageTest extends BaseClass{
  @Test
  public void select() {
	  HomePage hp=new HomePage(driver);
	  Assert.assertTrue(hp.isVisible());
	  hp.select_departure("Paris");
	  hp.select_destination("Rome");
	  hp.click_findFlight();
	  String expected_title="BlazeDem - reserve";
	  Assert.assertEquals(expected_title, driver.getTitle());
  }
}
