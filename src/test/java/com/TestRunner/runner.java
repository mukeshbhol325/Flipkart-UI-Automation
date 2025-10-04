package com.TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/*#import org.junit.runner.RunWith;

#import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;*/

@SuppressWarnings("deprecation")
//@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resources/Features",
glue={"com/Stepdefination","com.Hooks"},plugin= {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},tags= "@tc006")
public class runner extends AbstractTestNGCucumberTests{

	
	
	
}
