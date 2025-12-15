package com.test;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.base.BaseClass;
import com.step.report;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\Feature",glue = "com.step",plugin = {
        "pretty",
        "json:target/cucumber.json",
        "html:target/cucumber-html-report",
        "junit:target/cucumber.xml"
    })
public class TestRunner extends BaseClass{

	@AfterClass
	public static void afterclass() throws FileNotFoundException, IOException {

		report.generateJvmReport(System.getProperty("user.dir")+getPropertyFileValue("jsonPath"));

	}

}
