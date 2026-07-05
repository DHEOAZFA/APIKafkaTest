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
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable
import kafka.KafkaConsumerHelper
import groovy.json.JsonSlurper

/*
 * TEST CASE: Katalon bertindak sebagai CONSUMER untuk topic Kafka
 * Membutuhkan Kafka broker aktif di localhost:9092 (lihat docker-compose.yml)
 */

String bootstrapServers = 'localhost:9092'
String topic = 'test-topic'
int maxWaitSeconds = 15

List<String> messages = KafkaConsumerHelper.consumeMessages(bootstrapServers, topic, maxWaitSeconds)

assert messages.size() > 0 : 'Tidak ada pesan yang diterima dari topic ' + topic

def json = new JsonSlurper().parseText(messages[0])
assert json.id != null : 'Field id harus ada di pesan Kafka'
assert json.message != null : 'Field message harus ada di pesan Kafka'

println('Kafka consumer test berhasil. Total pesan diterima: ' + messages.size())
println('Isi pesan pertama: ' + messages[0])
