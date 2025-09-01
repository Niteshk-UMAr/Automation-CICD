package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="C:/Users/nites/FrameworkDesign/src/test/java/Cucumber",glue="Framework.stepDefinitions",
monochrome=true, tags = "@Regression", plugin= {"html:taget/cucumber.html"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests{
	
	
	
	

}
