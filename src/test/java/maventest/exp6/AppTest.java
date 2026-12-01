package maventest.exp6;

import java.io.File;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AppTest {

    @Test
    public void openLocalHtml() {
        WebDriver driver = new ChromeDriver();
        
        // Gets the exact file:/// path to your index.html in exp6/src/main
        File htmlFile = new File("src/main/index.html");
        driver.get(htmlFile.getAbsolutePath());
    }
}
