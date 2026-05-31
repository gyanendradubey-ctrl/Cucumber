package TestRunner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
		features = ".//Features/LoginFeature.feature", // Fixed the typo here (.feture -> .feature)
		glue = "StepDefinition",
		//dryRun = true,
		dryRun = false,
		monochrome = true,
		plugin = {"pretty", "html:target/Cucumber-reports/loginreports.html"}
		)

   public class Run 
        {


	          	//this class will be empty
           }
