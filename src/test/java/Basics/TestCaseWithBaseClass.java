package Basics;

import static org.testng.Assert.fail;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.DwsBase;

public class TestCaseWithBaseClass extends DwsBase {

    @Test
    public void main() {
        String Passdata = "Jwellery";

        WebElement searchField = driver.findElement(By.id("small-searchterms"));
        searchField.sendKeys(Passdata);

        if (Passdata.equals(searchField.getAttribute("value"))) {
            System.out.println("data is Successfully passed");
        }
        else {
            postCondition();
            fail("data is not present and TestCase Fail");
        }
    }
}
