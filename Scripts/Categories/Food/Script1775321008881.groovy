import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.scrollToElement(findTestObject('Admin_Portal/categories/Food/div_Food'), 0)

WebUI.click(findTestObject('Admin_Portal/categories/Food/div_Food'))

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\Categories\\Food\\screenShot.png')

WebUI.scrollToPosition(0, 9999)

WebUI.scrollToPosition(0, 0)

WebUI.setText(findTestObject('Admin_Portal/categories/Food/input_File'), 'BAVERAGES')

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Food/input_File'), Keys.chord(Keys.CONTROL, 'a'))

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Food/input_File'), Keys.chord(Keys.BACK_SPACE))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Action_v-input--selection-controls__rip_c74123'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Especial Test Shops_v-input--selection-_4238b0'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_Especial Test Shops_v-input--selection-_4238b0'))

WebUI.click(findTestObject('Admin_Portal/categories/Food/div_Test_v-input--selection-controls__ripple'))

WebUI.click(findTestObject('Admin_Portal/categories/Food/div_Test_v-input--selection-controls__ripple'))

WebUI.click(findTestObject('Admin_Portal/categories/Food/div_Test_v-input--selection-controls__rippl_bef9bd'))

WebUI.click(findTestObject('Admin_Portal/categories/Food/div_Test_v-input--selection-controls__rippl_bef9bd'))

WebUI.scrollToElement(findTestObject('Admin_Portal/categories/Food/i_edit'), 0)

WebUI.click(findTestObject('Admin_Portal/categories/Food/i_edit'))

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Food/input_Edit Category(Food)_First'), Keys.chord(Keys.CONTROL, 
        'a'))

WebUI.sendKeys(findTestObject('Admin_Portal/categories/Food/input_Edit Category(Food)_First'), Keys.chord(Keys.BACK_SPACE))

WebUI.setText(findTestObject('Admin_Portal/categories/Food/input_Edit Category(Food)_First'), 'Kirana')

WebUI.uploadFile(findTestObject('Admin_Portal/categories/Food/input_text_1'), 'C:\\Users\\Admin\\Downloads\\Shop.JPG')

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_UPDATE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_okay'))

WebUI.click(findTestObject('Admin_Portal/categories/Food/a_Food'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/categories/Shop/div_ADD'))

WebUI.setText(findTestObject('Admin_Portal/categories/Food/input_Edit Category(Food)_First'), 'Wine shop')

WebUI.uploadFile(findTestObject('Object Repository/Admin_Portal/categories/Shop/input_text_1'), 'C:\\Users\\Admin\\Downloads\\Wine_shop.JPG')

WebUI.click(findTestObject('Admin_Portal/categories/Shop/div_UPDATE'))

WebUI.click(findTestObject('Admin_Portal/categories/Shop/div_okay'))

WebUI.click(findTestObject('Admin_Portal/categories/Shop/a_Shop'))

