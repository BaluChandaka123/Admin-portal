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

WebUI.callTestCase(findTestCase('News_Center/News_Center'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/div_history                                _99aa05'))

WebUI.waitForElementVisible(findTestObject('Admin_Portal/News_Center/NewsCenter_History/i_arrow_drop_down'), 10)

WebUI.scrollToElement(findTestObject('Admin_Portal/News_Center/NewsCenter_History/i_arrow_drop_down'), 0)

WebUI.click(findTestObject('Admin_Portal/News_Center/NewsCenter_History/i_arrow_drop_down'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/div_100'))

WebUI.scrollToPosition(0, 9999)

WebUI.scrollToPosition(0, 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/th_Titlearrow_upward'), 
    5)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/th_Datearrow_upward'), 
    5)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/th_Recipientsarrow_upward'), 
    5)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/th_Expiryarrow_upward'), 
    5)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/th_View'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/i_visibility'))

WebUI.takeScreenshot('C:\\Users\\Admin\\Documents\\Admin_Portal\\News_Center\\NewsCenter_History\\history.png')

WebUI.click(findTestObject('Object Repository/Admin_Portal/News_Center/NewsCenter_History/div_CLOSE'))

