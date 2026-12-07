package tr.edu.sakarya.bil002.ui.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Tum .feature dosyalarini (src/test/resources/features) Cucumber ile calistiran kosucu.
 * Calistirma: mvn test   (tarayici gorunmeden: mvn test -Dheadless=true)
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME,
        value = "tr.edu.sakarya.bil002.ui.stepdefs,tr.edu.sakarya.bil002.ui.support")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-rapor/cucumber.html, json:target/cucumber-rapor/cucumber.json")
public class CucumberTestRunner {
}
