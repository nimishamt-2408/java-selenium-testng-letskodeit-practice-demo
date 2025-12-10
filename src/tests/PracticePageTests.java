package tests;

import base.BaseClass;
import pages.PracticePage;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.LogStatus;

public class PracticePageTests extends BaseClass {

	/**
	 * Test to verify the title of the homepage.
	 * Steps:
	 *  1. Get the current page title from the WebDriver.
	 *  2. Assert that the title contains the expected keyword "Practice".
	 */
    @Test(priority = 1)
    public void verifyTitle() {
    	try {
	        Assert.assertTrue(driver.getTitle().contains("Practice"));
	        test.log(LogStatus.PASS, "Test: Verify homepage title");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "homepage title Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_HomepageTitleTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "homepage title Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_HomepageTitleTest");
			throw ae;
		}
    }

    /**
     * Test to verify entering text into the name input field on the Practice Page.
     * Steps:
     *  1. Enter a name into the text field.
     *  2. Validate that the entered value is correctly reflected in the input box.
     */
    @Test(priority = 2)
    public void enterNameTest() {
    	try {
    		PracticePage page = new PracticePage(driver);
            page.enterName("John");
            
            Assert.assertEquals(page.getEnteredName(), "John");
            test.log(LogStatus.PASS, "Test: Verify the entered text");
		} catch (Exception e) {
			test.log(LogStatus.FAIL, "Textbox Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_TextboxHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Textbox Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_TextboxHandlingTest");
			throw ae;
		}
        
    }

    /**
     * Test to verify basic alert functionality on the Practice Page.
     * Steps:
     *  1. Trigger a simple alert and capture its text.
     *  2. Accept the alert.
     *  3. Validate that the alert text contains the expected name.
     */
    @Test(priority = 3)
    public void alertButtonTest() {
    	try {
	        PracticePage page = new PracticePage(driver);
	        String text = page.clickAlertAndGetText();
	        page.acceptAlert();
	        
	        Assert.assertTrue(text.contains("John"));
	        test.log(LogStatus.PASS, "Test: Verify alert text contains entered name");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Alert button Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_AlertButtonHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Alert button Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_AlertButtonHandlingTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify confirm alert functionality on the Practice Page.
     * Steps:
     *  1. Enter a name into the input field.
     *  2. Trigger the confirm alert and capture its text.
     *  3. Dismiss the confirm alert.
     *  4. Validate that the alert text contains the entered name.
     */
    @Test(priority = 4)
    public void confirmButtonTest() {
    	try {
	        PracticePage page = new PracticePage(driver);
	        page.enterName("Sam");
	        
	        String text = page.clickConfirmAndGetText();
	        page.dismissConfirm();
	        
	        Assert.assertTrue(text.contains("Sam"));
	        test.log(LogStatus.PASS, "Test: Verify confirm alert text contains entered name");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Confirm button Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_ButtonHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Confirm button Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_ButtonHandlingTest");
			throw ae;
		}
    }

    /**
     * Test to verify checkbox selection on the Practice Page.
     * Steps:
     *  1. Select all available checkboxes.
     *  2. Validate that each checkbox is successfully checked.
     */
    @Test(priority = 5)
    public void checkboxTest() {
    	try {
	        PracticePage page = new PracticePage(driver);
	        page.selectCheckboxes();
	        
	        Assert.assertTrue(page.isChecked("bmwcheck"));
	        Assert.assertTrue(page.isChecked("benzcheck"));
	        Assert.assertTrue(page.isChecked("hondacheck"));
	        test.log(LogStatus.PASS, "Test: Verify all checkboxes are selected");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Checkbox handling Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_CheckboxHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Checkbox handling Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_CheckboxHandlingTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify radio button selection behavior on the Practice Page.
     * Steps:
     *  1. Click all available radio buttons in sequence.
     *  2. Confirm that the last clicked radio button ("Honda") is selected.
     */
    @Test(priority = 6)
    public void testRadioButtons() {
    	try {
    		PracticePage page = new PracticePage(driver);
    		page.clickRadioButtons();
    		
	        Assert.assertTrue(page.isRadioSelected("hondaradio"), "Test: Honda radio should be selected last");
	        test.log(LogStatus.PASS, "Test: Verify Radio button handling");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Radio button handling Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_RadioButtonTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Radio button handling Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_RadioButtonHandlingTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify selecting options from a dropdown menu on the Practice Page.
     * Steps:
     *  1. Select different dropdown values one after another.
     *  2. Validate that the last selected value is correctly reflected in the UI.
     */
    @Test(priority = 7)
    public void testDropdown() {
    	try {
    		PracticePage page = new PracticePage(driver);
    		page.selectDropdown("BMW");
    		page.selectDropdown("Benz");
    		page.selectDropdown("Honda");
    		
	        Assert.assertEquals(page.getSelectedDropdown(), "Honda");
	        test.log(LogStatus.PASS, "Test: Verify dropdown selection");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Dropdown handling Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_DropdownHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Dropdown handling Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_DropdownHandlingTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify mouse-hover action and the functionality of the "Top" link.
     * Steps:
     *  1. Perform mouse hover on the menu and click the "Top" option.
     *  2. Check that the page scrolls back to the top.
     */
    @Test(priority = 8)
    public void testMousehover() throws InterruptedException {
    	try {
    		PracticePage page = new PracticePage(driver);
    		page.hoverAndClickTop();
    		// Verify scroll to top by checking scroll position
    		Double scrollY = (Double) ((JavascriptExecutor) driver).executeScript("return window.pageYOffset;");
            Assert.assertTrue(Math.round(scrollY) <= 2, "Page should be scrolled to the top");
	        test.log(LogStatus.PASS, "Test: Verify Mouserhover and Top link click");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "Mouserhover handling Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_MouserhoverTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "Mouserhover handling Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_MouserhoverTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify interaction with an iframe on the Practice Page.
     * Steps:
     *  1. Switch to the iframe and enter text.
     *  2. Return to the main page.
     *  3. Validate the main heading remains correct after iframe interaction.
     */
    @Test(priority = 9)
    public void testIFrame(){
    	try {
    		PracticePage page = new PracticePage(driver);
    		String mainHeading = page.enterTextInIframe("API Automation");
    		
    		Assert.assertEquals(mainHeading, "Practice Page", "Main heading should match after iframe interaction");
	        test.log(LogStatus.PASS, "Test: Verify IFrame interaction");
    	} catch (Exception e) {
			test.log(LogStatus.FAIL, "IFrame handling Test Failed due to exception: " + e.getMessage());
			addScreenCapture("Failed_iFrameHandlingTest");
			throw e;
		} catch (AssertionError ae) {
			test.log(LogStatus.FAIL, "IFrame handling Test Failed due to assertion error: " + ae.getMessage());
			addScreenCapture("Failed_iFrameHandlingTest");
			throw ae;
		}
    }
    
    /**
     * Test to verify handling of JavaScript alerts on the Practice Page.
     * Steps:
     *  1. Enter name into the input field.
     *  2. Trigger an alert and capture its text.
     *  3. Validate the alert contains the entered name.
     *  4. Accept the alert and log the test result.
     */
    @Test(priority = 10)
    public void testAlertHandling() {
        try {
            PracticePage page = new PracticePage(driver);
            page.enterName("Alice");

            String alertText = page.clickAlertAndGetText();
            page.acceptAlert();
            Assert.assertTrue(alertText.contains("Alice"), "Alert text should contain the entered name");

            test.log(LogStatus.PASS, "Test: Verify alert text and accept successfully");
        } catch (Exception e) {
            test.log(LogStatus.FAIL, "Alert handling Test Failed due to exception: " + e.getMessage());
            addScreenCapture("Failed_alertHandlingTest");
            throw e;
        } catch (AssertionError ae) {
            test.log(LogStatus.FAIL, "Alert handling Test Failed due to assertion error: " + ae.getMessage());
            addScreenCapture("Failed_alertHandlingTest");
            throw ae;
        }
    }
    
    /**
     * Captures a screenshot and attaches it to the test report.
     *
     * @param screenshotName the desired name for the saved screenshot file
     */
    public void addScreenCapture(String screenshotName) {
    	String screenshotPath = captureScreenshot(screenshotName + System.currentTimeMillis());
		test.log(LogStatus.FAIL, "Screenshot on failure: " + test.addScreenCapture(screenshotPath));
    }

}
