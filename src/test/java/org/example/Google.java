package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.List;

public class Google {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {

        //Creating an object for the webDriver class
        driver = new ChromeDriver();

        //get the url
        driver.get("https://www.google.com/");

        //to maximize the window
        driver.manage().window().maximize();

        //Declaration of Explicit wait
        wait = new WebDriverWait(driver, Duration.ofMinutes(2));
    }

    //  Test 1: Count and print all links
    @Test(priority = 1)
    public void countAndPrintLinks() {
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links: " + links.size());

        for (WebElement link : links) {
            System.out.println(link.getText());
        }
    }

    //  Test 2: Search and handle auto‑suggestions
    @Test(priority = 2)
    public void googleSearchTest() throws Exception {
        //Type "Cognizant" in search text box.
        WebElement search = driver.findElement(By.xpath("//*[@id='APjFqb']"));
        search.sendKeys("Cognizant");

        //Find the number of search options displayed.
        By suggestionsLocator = By.xpath("//ul[@role='listbox']//li//div[@role='option']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionsLocator));

        List<WebElement> searches = driver.findElements(suggestionsLocator);
        System.out.println("Number of searches : " + searches.size());

        //Take the screenshot of the options displayed.
        WebElement featuredProducts = driver.findElement(By.xpath("//*[@id='Alh6id']/div[1]/div/ul"));
        File sourcefile = featuredProducts.getScreenshotAs(OutputType.FILE);
        File targetfile = new File(System.getProperty("user.dir") + "\\screenshots\\searches.png");
        sourcefile.renameTo(targetfile);

        //Print all the search options.
        for (WebElement s : searches) {
            System.out.println(s.getText());
        }
    }

    // Test 3: Perform Google search
    @Test(priority = 3)
    public void clickGoogleSearch() {
        //Click on Google Search button.
        By suggestionLocator = By.name("btnK");
        wait.until(ExpectedConditions.elementToBeClickable(suggestionLocator)).click();
    }

    // Test 4: Fetch result count under "All"
    @Test(priority = 4)
    public void fetchAllResultsCount() throws Exception {
        //Find the number of search results displayed as “About XXXXX results”.
        WebElement tool = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//span[contains(text(),'Tools')]")));
        tool.click();

        try {
            WebElement aboutResults = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("result-stats")));
            String text = aboutResults.getText();
            String AboutXXXresults = text.replaceAll("\\s*\\(.*?\\)", "").trim();
            System.out.println("About search results: " + AboutXXXresults);

            String allNumber = AboutXXXresults.substring(AboutXXXresults.indexOf("t") + 1, AboutXXXresults.indexOf("results") - 1);
            System.out.println("count of all results: " + allNumber);
        } catch (TimeoutException e) {
            System.out.println("ERROR: Unable to locate result count text");
        }

        tool.click();

        //Screenshot - All
        File allSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(allSrc.toPath(),
                new File(System.getProperty("user.dir") + "\\screenshots\\all.png").toPath(),
                StandardCopyOption.REPLACE_EXISTING);
    }

    // Test 5: Fetch News results count
    @Test(priority = 5)
    public void fetchNewsResultsCount() throws Exception {
        By newsTab = By.xpath("//div[@role='listitem']//*[contains(text(),'News')]");
        wait.until(ExpectedConditions.elementToBeClickable(newsTab)).click();

        WebElement newstool = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//span[contains(text(),'Tools')]")));
        newstool.click();

        try {
            WebElement newsStats = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(),'About') and contains(text(),'results')]")));
            String text1 = newsStats.getText();
            String newsresult = text1.replaceAll("\\s*\\(.*?\\)", "").trim();
            String newsnumber = newsresult.replaceAll("[^0-9,]", "");
            System.out.println("count of news results: " + newsnumber);

        } catch (TimeoutException e) {
            System.out.println("NEWS results stats not available");
        }

        newstool.click();

        File newsSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(newsSrc.toPath(),
                new File(System.getProperty("user.dir") + "\\screenshots\\news.png").toPath(),
                StandardCopyOption.REPLACE_EXISTING);
    }

    // Test 6: Images tab screenshot
    @Test(priority = 6)
    public void captureImagesTab() throws Exception {
        //Images
        By imagesTab = By.xpath("//div[@role='listitem']//*[contains(text(),'Images')]");
        wait.until(ExpectedConditions.elementToBeClickable(imagesTab)).click();

        File imgSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(imgSrc.toPath(),
                new File(System.getProperty("user.dir") + "\\screenshots\\images.png").toPath(),
                StandardCopyOption.REPLACE_EXISTING);
    }

    //  Test 7: Videos results count
    @Test(priority = 7)
    public void fetchVideoResultsCount() throws Exception {
        By videosTab = By.xpath("//div[@role='listitem']//span[contains(text(),'Videos')]");
        wait.until(ExpectedConditions.elementToBeClickable(videosTab)).click();

        File videoSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(videoSrc.toPath(),
                new File(System.getProperty("user.dir") + "\\screenshots\\videos.png").toPath(),
                StandardCopyOption.REPLACE_EXISTING);

        WebElement videotool = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div//span[contains(text(),'Tools')]")));
        videotool.click();

        try {
            WebElement videoStats = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'About') and contains(text(),'results')]")));
            String text3 = videoStats.getText();
            String Videoresults = text3.replaceAll("\\s*\\(.*?\\)", "").trim();
            String videoNumber = Videoresults.replaceAll("[^0-9,]", "");
            System.out.println("Count of the video results: " + videoNumber);
        } catch (TimeoutException e) {
            System.out.println("VIDEOS results stats not available");
        }

        videotool.click();
    }
    @AfterClass
    public void tearDown() {

        driver.quit();
    }
}