package runner;

import io.cucumber.testng.CucumberOptions;
import steps.BaseClass;

@CucumberOptions(features = "src/main/java/features",glue ="steps",monochrome=true,publish=true,tags="@smoke")
public class RunnerClass extends BaseClass {

}
