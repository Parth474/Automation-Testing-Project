	package testrunner;
	
	import io.cucumber.testng.CucumberOptions;
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	
	
	@CucumberOptions(
	    features = "src/test/resources/features",
	    glue = {"stepdefinitions", "hooks"},
	    plugin = {
	    		"pretty", 
	    		"html:target/cucumber-report.html",
	    		"testng:target/testng-cucumber.xml"},
	    monochrome = true
	)
	public class TestRunner extends AbstractTestNGCucumberTests {}
	
	
