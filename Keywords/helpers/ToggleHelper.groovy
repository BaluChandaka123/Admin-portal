package helpers

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.interactions.Actions

public class ToggleHelper {
	/**
	 * Click all toggle elements on the page twice (JS fallback included).
	 */
	@Keyword
	def clickAllToggles() {
		WebDriver driver = DriverFactory.getWebDriver()
		JavascriptExecutor js = (JavascriptExecutor) driver
		Actions actions = new Actions(driver)

		int toggleCount = driver.findElements(By.xpath("//div[contains(@class,'v-input--selection-controls')]")).size()

		for (int i = 1; i <= toggleCount; i++) {
			WebElement toggle = driver.findElement(By.xpath("(//div[contains(@class,'v-input--selection-controls')])[" + i + "]"))
			String label = toggle.getText()
			println("Testing toggle #" + i + " → " + label)

			// First click
			try {
				WebUI.click(toggle)
			} catch (Exception e1) {
				try {
					js.executeScript("arguments[0].click();", toggle)
				} catch (Exception e2) {
					actions.moveToElement(toggle).click().perform()
				}
			}
			WebUI.delay(1)

			// Re-locate before second click
			toggle = driver.findElement(By.xpath("(//div[contains(@class,'v-input--selection-controls')])[" + i + "]"))

			// Second click
			try {
				WebUI.click(toggle)
			} catch (Exception e1) {
				try {
					js.executeScript("arguments[0].click();", toggle)
				} catch (Exception e2) {
					actions.moveToElement(toggle).click().perform()
				}
			}
			WebUI.delay(1)
		}
	}
}
