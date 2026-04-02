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

WebUI.callTestCase(findTestCase('Search/01Search_page'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Admin_Portal/i_arrow_drop_down'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'), 10)

WebUI.verifyElementText(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'), 'Vendor Location')

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Vendor Location'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/input_text'))

WebUI.setText(findTestObject('Object Repository/Admin_Portal/input_text_1'), '29750')

WebUI.verifyElementPresent(findTestObject('Admin_Portal/div_Search'), 20)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Search'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Reference'), 20)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Vendor'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Location Name'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/th_Action'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_29750'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor Parent ( 2975 )'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/td_Partner Vendor'), 10)

WebUI.click(findTestObject('Admin_Portal/i_arrow_right_alt'))

WebUI.navigateToUrl('https://stg-admin.pay.aw/search/vendor/outlets/details?queryString=29750')

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/a_DETAILS'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Details_v-input--selection-controls__ri_b5a048'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_Details_v-input--selection-controls__ri_b5a048'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/p_Reference   29750'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/p_Outlet Name   Partner Vendor'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/a_BANK'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/a_BANK'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/body_okay   okayPlease stand by  DisableEna_e66a5b'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/b_Aruba Bank'), 10)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/p_Bank Account Number 2512000190'), 10)

WebUI.click(findTestObject('Object Repository/Admin_Portal/body_okay   okay        Please stand by Dis_5d51bf'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1200 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0100 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_2'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0200 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_3'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0300 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_4'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0400 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_5'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0500 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_check_box_outline_blank'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0600 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_6'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0700 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_7'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0800 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_8'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0900 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_9'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1000 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_10'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1100 AM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_11'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1200 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_12'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0100 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_13'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0200 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_14'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0300 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_15'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0400 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_16'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0500 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_17'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_17'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0600 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_18'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0700 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_19'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0800 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_20'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_0900 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_21'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1000 PM'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_22'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_1100 PM'), 5)

WebUI.verifyElementPresent(findTestObject('Object Repository/Admin_Portal/div_SAVE'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_SAVE'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_SAVE_1'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/h5_Time Slots Updated'), 5)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/div_okay'), 5)

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_okay'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_22'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_21'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_20'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_19'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_18'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_17'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_16'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_13'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_23'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_14'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_15'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_12'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_11'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_10'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_9'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_8'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_7'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_6'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_5'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_4'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_3'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_2'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_TIME SLOTS - AUTO BANK OUT_v-input--sel_c62dbd'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_SAVE_1'))

WebUI.click(findTestObject('Object Repository/Admin_Portal/div_okay'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/a_CONTACT'), 10)

WebUI.click(findTestObject('Admin_Portal/a_CONTACT'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/h5_Contact'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/div_Address  Airport Queen Beatrix Internat_0b7746'), 20)

WebUI.click(findTestObject('Admin_Portal/div_EDIT'))

WebUI.verifyElementPresent(findTestObject('Admin_Portal/h5_Edit Contact'), 10)

WebUI.scrollToElement(findTestObject('Admin_Portal/div_update'), 10)

WebUI.verifyElementPresent(findTestObject('Admin_Portal/div_update'), 10)

WebUI.click(findTestObject('Admin_Portal/div_update'))

WebUI.click(findTestObject('Admin_Portal/div_okay'))

