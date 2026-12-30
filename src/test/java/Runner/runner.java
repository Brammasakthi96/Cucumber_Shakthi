package Runner;


import io.cucumber.testng.CucumberOptions.SnippetType;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= {"src/test/java/Feature/Login.feature"},
		dryRun=!true,
		glue="Stepdefinition",
		snippets=SnippetType.CAMELCASE
		)
public class runner extends AbstractTestNGCucumberTests {

}
