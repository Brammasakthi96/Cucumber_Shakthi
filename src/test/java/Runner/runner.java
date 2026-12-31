package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;
@CucumberOptions(
		features= {"src/test/java/Features/login.feature"},
		dryRun=!true,
		glue="stepdefinition",
		snippets=SnippetType.CAMELCASE
		)
public class runner extends AbstractTestNGCucumberTests {
}
