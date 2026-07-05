import <WiFi.h>;
import <WiFiClient.h>; 
import <Pushsafer.h>; 
 
// Pushsafer private or alias key 
define PushsaferKey "VW1ZCNREaXRb33KIykhS"; 
 const int motionSensor = 7; const int led = 3;  int motionStateCurrent = LOW; int motionStatePrevious = LOW; 
 
// Initialize Wifi connection to the router char ssid[] = "Heyhoooo";     // your network SSID (name) char password[] = "muni123abc"; // your network key 
 
WiFiClient client; 
Pushsafer pushsafer(PushsaferKey, client); 
 struct PushSaferInput input; 
 
void setup() { 
  Serial.begin(9600); 
 
  // Set WiFi to station mode and disconnect from an AP if it was Previously 
  // connected 
  WiFi.mode(WIFI_STA);   WiFi.disconnect();   delay(100); 
 
  // Attempt to connect to Wifi network: 
  Serial.print("Connecting Wifi: "); 
  Serial.println(ssid); 
  WiFi.begin(ssid, password); 
 
  while (WiFi.status() != WL_CONNECTED) {     Serial.print(".");     delay(500); 
  } 
 
  Serial.println(""); 
  Serial.println("WiFi connected"); 
  Serial.print("IP address: "); 
  Serial.println(WiFi.localIP());  

  pushsafer.debug = true; 
     input.message = "There is a motion detected!";   input.title = "ALERT";   input.sound = "8";   input.vibration = "1";   input.icon = "114";   input.iconcolor = "#FF0000";   input.priority = "1";   input.device = "a";   input.url = "https://www.pushsafer.com";   input.urlTitle = "Open Pushsafer.com";   input.picture = "";   input.picture2 = "";   input.picture3 = "";   input.time2live = "";   input.retry = "";   input.expire = "";   input.confirm = "";   input.answer = "";   input.answeroptions = "";   input.answerforce = ""; 
   pinMode(motionSensor, INPUT);   pinMode(led, OUTPUT); 
}  
void loop() {   motionStatePrevious = motionStateCurrent;   motionStateCurrent = digitalRead(motionSensor); 
   if (motionStatePrevious == LOW && motionStateCurrent == HIGH){     pushsafer.sendEvent(input); // Push notifications to mobile phone      
    Serial.println("Motion detected!"); 
         digitalWrite(led, HIGH);     delay(100);     digitalWrite(led, LOW);     delay(100);     digitalWrite(led, HIGH);     delay(100);     digitalWrite(led, LOW);     delay(100); 
    digitalWrite(led, HIGH);     delay(100);     digitalWrite(led, LOW);     delay(100); 

    digitalWrite(led, HIGH);       
  }   
  else if (motionStatePrevious == HIGH && motionStateCurrent == LOW){     Serial.println("Motion stopped!");     digitalWrite(led, LOW); 
  } 
} 
