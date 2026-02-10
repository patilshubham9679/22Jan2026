package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
    features = {"F:\\22Jan\\src\\test\\resources\\CoverFoxFeatureFile\\CoverFoxHelthInsurance.feature"}
    ,glue= {"stepDefination","hooks"}
    ,plugin= {"pretty","html:target/cucumber-reports/reports.html"}
    ,publish = true
    		//,tags="@1stSceanrio"
    		,dryRun=false
    )

    		


public class HelthInsuranceRunner extends AbstractTestNGCucumberTests{
	
}