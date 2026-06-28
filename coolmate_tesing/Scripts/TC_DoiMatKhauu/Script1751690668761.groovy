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

WebUI.navigateToUrl('https://www.coolmate.me/')

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_Close'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_CARE  SHARE_flex h-13 w-10.5 cursor-_471726'))

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_Hoc_username'), 
    sdt)

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_EmailST ca bn_password'), 
    matkhau)

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_ng nhp'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_Close_1'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_CARE  SHARE_ml-3 flex h-13 w-10.5 cu_b053fc'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/a_I N TI KHON'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_Cp nht'))

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_Chnh sa thng tinti khon_old_password'), 
    matkhaucu)

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_Mt khu c_password'), 
    matkhaumoi)

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_Mt khu mi_password_confirmation'), 
    nhaplaimatkhaumoi)

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_cp nht mt khu'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_Close'))

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_CARE  SHARE_flex h-13 w-10.5 cursor-_471726'))

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_Hoc_username'), 
    sdt)

WebUI.setText(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/input_EmailST ca bn_password'), 
    matkhaumoi)

WebUI.click(findTestObject('Object Repository/Page_COOLMATE - Thng Hiu Thi Trang Cht Lng _f244a5/button_ng nhp'))

