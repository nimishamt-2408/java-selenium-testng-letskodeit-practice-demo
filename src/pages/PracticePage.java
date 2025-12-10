package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PracticePage {

	private WebDriver driver;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
    }
    
    /* Page heading locator (used after returning from iframe to verify context). */
    private By pageHead = By.cssSelector("h1");

    /* Form and alert controls */
    private By nameBox = By.id("name");
    private By alertBtn = By.id("alertbtn");
    private By confirmBtn = By.id("confirmbtn");

    /* Checkboxes */
    private By bmwCheck = By.id("bmwcheck");
    private By benzCheck = By.id("benzcheck");
    private By hondaCheck = By.id("hondacheck");

    /* Radio buttons */
    private By bmwRadio = By.id("bmwradio");
    private By benzRadio = By.id("benzradio");
    private By hondaRadio = By.id("hondaradio");
    
    /* Dropdown */
    private By dropdown = By.id("carselect");
    
    /* Mouse hover target and the link that becomes visible on hover */
    private By mouseHover = By.id("mousehover");
    private By topLink = By.cssSelector("a[href='#top']");

    /* Iframe and element inside it */
    private By iframe = By.id("courses-iframe");
    private By iframeSearch = By.xpath("//input[@id='search']");

    /**
     * Enter text into the name input field.
     *
     * @param name text to enter
     */
    public void enterName(String name) {
        driver.findElement(nameBox).sendKeys(name);
    }

    /**
     * Read the currently entered value from the name input.
     *
     * @return the value attribute of the name input
     */
    public String getEnteredName() {
        return driver.findElement(nameBox).getAttribute("value");
    }
    
    /**
     * Clicks the alert button and returns the alert text.
     *
     * @return alert dialog text
     */
    public String clickAlertAndGetText() {
        driver.findElement(alertBtn).click();
        return driver.switchTo().alert().getText();
    }
    
    /**
     * Clicks the confirm button and returns the confirmation text.
     *
     * @return confirm dialog text
     */
    public String clickConfirmAndGetText() {
    	driver.findElement(confirmBtn).click();
    	return driver.switchTo().alert().getText();
    }

    /**
     * Accepts the currently displayed alert.
     */
    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }

    /**
     * Dismisses the currently displayed confirm dialog.
     */
    public void dismissConfirm() {
        driver.switchTo().alert().dismiss();
    }

    /**
     * Clicks all example checkboxes on the page.
     * Safe to call repeatedly; elements are toggled by click.
     */
    public void selectCheckboxes() {
        driver.findElement(bmwCheck).click();
        driver.findElement(benzCheck).click();
        driver.findElement(hondaCheck).click();
    }

    /**
     * Helper to check whether a checkbox with the given id is selected.
     *
     * @param id element id to check
     * @return true if selected, false otherwise
     */
    public boolean isChecked(String id) {
        return driver.findElement(By.id(id)).isSelected();
    }

    /**
     * Clicks the radio buttons in sequence.
     */
    public void clickRadioButtons() {
        driver.findElement(bmwRadio).click();
        driver.findElement(benzRadio).click();
        driver.findElement(hondaRadio).click();
    }

    /**
     * Checks whether a radio button with the given id is selected.
     *
     * @param id radio button element id
     * @return true if selected
     */
    public boolean isRadioSelected(String id) {
        return driver.findElement(By.id(id)).isSelected();
    }

    /**
     * Selects a value from the cars dropdown by visible text.
     *
     * @param value visible text of the option to select
     */
    public void selectDropdown(String value) {
        Select select = new Select(driver.findElement(dropdown));
        select.selectByVisibleText(value);
    }
    
    /**
     * Returns the currently selected option text from the cars dropdown.
     *
     * @return selected option text
     */
	public String getSelectedDropdown() {
		Select select = new Select(driver.findElement(dropdown));
		return select.getFirstSelectedOption().getText();
	}

	 /**
     * Performs a mouse hover over the hover target to reveal the "Top" link
     *
     * @throws InterruptedException if sleep is interrupted
     */
    public void hoverAndClickTop() throws InterruptedException {
        Actions act = new Actions(driver);
        act.moveToElement(driver.findElement(mouseHover)).perform();
        Thread.sleep(1000);
        driver.findElement(topLink).click();
    }

    /**
     * Switches into the example iframe, enters text into its search box,
     * then switches back to the main document and returns the main page heading.
     *
     * @param txt text to enter inside the iframe search box
     * @return the main page heading text (from outside the iframe)
     */
    public String enterTextInIframe(String txt) {
        driver.switchTo().frame(driver.findElement(iframe));
        driver.findElement(iframeSearch).sendKeys(txt);
        driver.switchTo().defaultContent();
        String mainHeading = driver.findElement(pageHead).getText();
        return mainHeading;
    }
}
