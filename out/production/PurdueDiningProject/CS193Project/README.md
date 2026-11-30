# PurdueDiningProject
CS19300 Assignment, will take the nutrients and macros of a serving of food and either add or remove them from a diet plan.
Beyond just that, it will take into consideration how many calories & macros each serving of food would be and recommend a meal based on that. 



<img width="1160" height="1134" alt="image" src="https://github.com/user-attachments/assets/6e5541f0-6a7a-4897-8313-4fbe32b0770b" />


The problem: this program will try to solve the issue of tracking macros and calories within the Purdue Dining experience. Trying to track Purdue Dining meals using normal/ordinary tracking software like "MacroFactor" can become a headache as you try your best to match the meal at Purdue with the preset ingredients that common macro tracking software try to accomplish. 


How it works: 
Basically it will take a lot of biometric data on you. Using your weight and height it will calculate how much calories your should likely consume for a healthy amount. This is changed by factors such as life style, gender, and whether you are deficient in certain macros. The calories are built as more of a reminder since people aim for many different directions when it comes to gaining or losing weight. This tracker will only take into consideration whether you are deficient for the week. 

<img width="1548" height="1252" alt="image" src="https://github.com/user-attachments/assets/948fe27e-6af4-41b6-a001-afe4445a8fc0" />


This diagram is followed through with the steps taken within the Purdue Dining Project.

Tech Stack: Java, VSCode, the Purdue Dining API. Most notable libraries and imports used were: buffered readers and writers in order to convey and send data between the user and the program; Certain HTTPS imports were typed with AI tutor ChatGPT. It taught me how to use certain HTTPS client side servers as well as how to retrieve the data that the Purdue Dining API would send out. 

Step by Step instructions - 

Simply clone the Repo and it should work, I did not do this outside of IntelliJ and VSCode so all the logic and stuff should work fine through the terminal. 

Inputs: <img width="1116" height="234" alt="image" src="https://github.com/user-attachments/assets/7b0e5595-e8cf-4cd5-8590-5567f7f70070" />

Height: 180cm
Weight: 60kg
Gender: Female
Activity Level: active
Dining Hall: Windsor


Outputs : <img width="2418" height="796" alt="image" src="https://github.com/user-attachments/assets/fe5b9ccd-1467-479d-a527-e40863810387" />


Roadmap: 

- API implementation [X]
- Metabolic Rate & Calorie
intake calculations [X]
- GUI and what it looks like [X]
- Storing variables for tracking a week [X]
- Month long tracking [ ]
- Making sure each day doesn't exceed the total calories [X]
- Creating your own workout routine instead of recommending [ ]
- Concrete or Scientific Macros 
& nutrients [X]
- Recommending Favorite food right when calorie goal isn't met [ ]
-Multiple favorite foods [ ]

Link to DEMO :






