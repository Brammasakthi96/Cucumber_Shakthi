package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;
@CucumberOptions(
		features= {"src/test/java/Feature/login.feature"},
		dryRun=false,
		glue="Stepdefinition",
		snippets=SnippetType.CAMELCASE,
		monochrome=true
		)
public class runner extends AbstractTestNGCucumberTests {

}
