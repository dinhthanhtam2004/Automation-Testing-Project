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

WebUI.navigateToUrl('https://myshoes.vn/')

WebUI.click(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/span_ng nhp'))

WebUI.click(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/a_ng nhp bng mt khu'))

WebUI.setText(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/input_S in thoi_telephone'), '0375842495')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/input_Mt khu_password'), 'AeepMw/Eks2+WHW587K34g==')

WebUI.click(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/button_ng nhp'))

WebUI.click(findTestObject('Object Repository/Page_Myshoes.vn - Giy Chnh Hng/span_Ti khon ca ti'))

WebUI.click(findTestObject('Object Repository/Page_Thng tin ti khon/a_Thay i s a ch'))

WebUI.click(findTestObject('Object Repository/Page_S a Ch/a_a ch mi'))

WebUI.setText(findTestObject('Object Repository/Page_S a Ch/input_H v tn_firstname'), 'tam')

WebUI.setText(findTestObject('Object Repository/Page_S a Ch/input_a ch_address_1'), 'so 160, ngo 140')

WebUI.click(findTestObject('Object Repository/Page_S a Ch/div_H v tn                                 _333515'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_S a Ch/select_--- Chn --- An GiangBc GiangBc KnBc _a8183d'), 
    '4044', true)

WebUI.click(findTestObject('Object Repository/Page_S a Ch/span_Tip tc'))

