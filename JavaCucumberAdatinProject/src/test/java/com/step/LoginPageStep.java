package com.step;

import org.junit.Assert;

import com.base.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPageStep extends BaseClass{


	@Given("User is on adatin login page")
	public void user_is_on_adatin_login_page() {
	    launchbrowser("https://adactinhotelapp.com/index.php");
	}
	@When("user enter valid userID {string}")
	public void user_enter_valid_user_id(String userID) {
	  
		SendText("//input[@id='username']", userID);
	}
	@When("user enter valid pass data {string}")
	public void user_enter_valid_pass_data(String pass) {
	   SendText("//input[@id='password']", pass);
	}
	@When("user  click the login button")
	public void user_click_the_login_button() {
	   
		baseclick("//input[@id='login']");
	}
	@Then("user validate the sucess {string}")
	public void user_validate_the_sucess(String msg) {
		
		String attText = AttText("//input[@id='username_show']");
	   
		Assert.assertEquals(attText,msg);
	}





}
