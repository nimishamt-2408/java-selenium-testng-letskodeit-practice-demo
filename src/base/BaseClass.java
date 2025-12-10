package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

/**
 * BaseClass provides common test setup and teardown utilities:
 * - Initializes WebDriver and opens the test page in @BeforeClass.
 * - Manages ExtentReports lifecycle.
 * - Provides a helper to capture screenshots during tests.
 *
 * Shared protected static fields `test` and `report` are used by subclasses/tests
 * to log steps to the report.
 */
public class BaseClass {

    public WebDriver driver;
    protected static ExtentTest test;
    protected static ExtentReports report;

    /**
     * Test setup executed once before any tests in the class.
     * - Sets geckodriver system property.
     * - Creates a FirefoxDriver, maximizes window, sets implicit wait.
     * - Navigates to the practice page and starts the ExtentReports test.
     */
    @BeforeClass
    public void setUp() {
    	System.setProperty("webdriver.gecko.driver", System.getenv("CHROME_DRIVER_PATH")));
		driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get("https://www.letskodeit.com/practice");
        
        String reportPath = System.getProperty("user.dir") + "\\LetsKodeItReportResults.html";
		report = new ExtentReports(reportPath);
		 report.addSystemInfo("Host Name", "Localhost")
         .addSystemInfo("Environment", "QA")
         .addSystemInfo("User Name", "Nimisha");
		test = report.startTest("LetsKodeIt");
    }

    /** Test teardown executed once after all tests in the class.
     * 
     */
    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
		if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
		report.endTest(test);
		report.flush(); // Writes everything to HTML
    }
    
    /**
     * Captures a screenshot and saves it under the `screenshots` folder.
     *
     * Returns the absolute path to the saved PNG file.
     * In case of an IOException the stack trace is printed and the method still returns the intended path.
     *
     * @param testName name used to form the screenshot filename (e.g. test method name)
     * @return destinationPath absolute path where the screenshot was saved
     */
    public String captureScreenshot(String testName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String destinationPath = System.getProperty("user.dir") + "\\screenshots\\" + testName + ".png";
        try {
			Files.copy(source.toPath(), Paths.get(destinationPath));
			
		} catch(IOException e) {
			e.printStackTrace();
		}
        return destinationPath; // return screenshot path
    }
}

