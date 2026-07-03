import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.waitForElementVisible(findTestObject('Admin_Portal/categories/Shop/div_Shop'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.waitForElementClickable(findTestObject('Admin_Portal/categories/Shop/div_Shop'), 5, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Shop'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Categories\\Shop\\screenshot.png', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 9999, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 0, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text'), 'books', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text'), Keys.chord(Keys.CONTROL, 'a'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text'), Keys.chord(Keys.BACK_SPACE), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Action_v-input--selection-controls__rip_c74123'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Action_v-input--selection-controls__rip_c74123'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Especial Test Shops_v-input--selection-_4238b0'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Especial Test Shops_v-input--selection-_4238b0'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_asdf_v-input--selection-controls__ripple'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_asdf_v-input--selection-controls__ripple'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Test_v-input--selection-controls__rippl_bef9bd'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Test_v-input--selection-controls__rippl_bef9bd'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToElement(findTestObject('Object Repository/Admin_Portal/categories/Shop/i_edit'), 0, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/i_edit'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Shop/input_Edit Category(Shop)_First'), Keys.chord(Keys.CONTROL, 
        'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Shop/input_Edit Category(Shop)_First'), Keys.chord(Keys.BACK_SPACE), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_Edit Category(Shop)_First'), 'Kirana', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text_1'), 'C:\\Users\\Admin\\Downloads\\Shop.JPG', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_UPDATE'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/a_Shop'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_ADD'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_Edit Category(Shop)_First'), 'Wine shop', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text_1'), 'C:\\Users\\Admin\\Downloads\\Wine_shop.JPG', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/categories/Shop/div_UPDATE'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/categories/Shop/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/categories/Shop/a_Shop'), FailureHandling.CONTINUE_ON_FAILURE)

