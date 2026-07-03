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

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_All'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 9999, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.scrollToPosition(0, 0, FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_Searchfilter_list'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_Search_id1'), 'Prasanna Reddy', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_Searchfilter_list'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_Search_id1'), Keys.chord(Keys.CONTROL, 
        'a'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.sendKeys(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_Search_id1'), Keys.chord(Keys.BACK_SPACE), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_Search_id1'), '6990220', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_Status_check1 (1)'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Admin_Portal/BroadCast_MessageBusiness/div_okay_scroll'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_add                                    _ea6c6e'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/input_text'), 'Test 01', FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_NEW MESSAGE_v-text-field__slot'), 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.setText(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/textarea'), 'Checking Notification', 
    FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/i_keyboard_arrow_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/i_keyboard_arrow_down'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_Send Message'), FailureHandling.CONTINUE_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/BroadCast_MessageBusiness/div_okay'), FailureHandling.CONTINUE_ON_FAILURE)

