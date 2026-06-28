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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.crabit.vn/')

WebUI.click(findTestObject('Object Repository/Page_Crabit Notebuck/li_ng nhpng k'))

WebUI.click(findTestObject('Object Repository/Page_Crabit Notebuck/a_ng nhp'))

WebUI.setText(findTestObject('Object Repository/Page_ng nhp ti khon/input_Email_email'), gmail)

WebUI.setText(findTestObject('Object Repository/Page_ng nhp ti khon/input_Mt khu_password'), matkhau)

WebUI.click(findTestObject('Object Repository/Page_ng nhp ti khon/input_Mt khu_btn btn-primary btn-style'))

WebUI.click(findTestObject('Object Repository/Page_Trang khch hng/a_i mt khu'))

WebUI.setText(findTestObject('Object Repository/Page_Thay i mt khu/input__OldPassword'), matkhaucu)

WebUI.setText(findTestObject('Object Repository/Page_Thay i mt khu/input__Password'), matkhaumoi)

WebUI.setText(findTestObject('Object Repository/Page_Thay i mt khu/input__ConfirmPassword'), nhaplaimatkhaumoi)

WebUI.click(findTestObject('Object Repository/Page_Thay i mt khu/button_t li mt khu'))

WebUI.delay(2)

WebUI.verifyTextPresent('Đổi password thành công', false)

WebUI.closeBrowser()

