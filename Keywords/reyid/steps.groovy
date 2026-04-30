package reyid

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class steps {

	def acceptCookies() {
		WebUI.click(findTestObject("Test Cases/TC_Pokedex_Search_Pikachu"))
	}
	
	def searchCard() {
		WebUI.click(findTestObject("Object Repository/HomePage/button_Pokedex"))
		WebUI.setText(findTestObject("Object Repository/HomePage/input_Search"), "Pikachu")
		WebUI.click(findTestObject("Object Repository/HomePage/button_Search"))
		WebUI.click(findTestObject("Object Repository/HomePage/button_Card"))
	}
	
	def scrollDown() {
		WebUI.scrollToPosition(0, 500)
	}
	
	def exploreMore() {
		WebUI.click(findTestObject("Object Repository/HomePage/button_Explore"))
	}
	
	
}
