package com.seleniumPractices;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GoogleSearchTest {

    private WebDriver driver;

    @Before
    public void setUp(){
//        System.setProperty("webdriver.chrome.driver", "./src/test/resources/chromedriver/chromedriver.exe");
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize(); //maximizar la ventana
        driver.get("https://google.com"); //abrir google. com
    }

    @Test
    public void testGooglePage() {
        WebElement searchBox = driver.findElement(By.id("APjFqb"));

        searchBox.clear();

        searchBox.sendKeys("Mauricio Zelaya");
        searchBox.submit();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        assertTrue(driver.getTitle().contains("https://www.google.com/search?q=Mauricio+Zelaya"));
    }

    @After
    public void tearDown(){
        driver.quit();
    }
}
