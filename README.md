# Travelcompanionapp

## Overview
Travel Companion App is an Android application developed in Kotlin to help international travellers perform quick and simple unit conversions. The app supports multiple conversion categories in one interface, making it easy for users to switch between different travel-related calculations.

## Features
- Currency conversion
- Fuel conversion
- Temperature conversion
- Simple and user-friendly interface
- Input validation and error handling
- Supports same-unit and different-unit conversion

## Conversion Categories

### Currency
- USD
- AUD
- EUR
- JPY
- GBP

### Fuel
- mpg
- km/L
- Gallon
- Liters
- Nautical Mile
- Kilometer

### Temperature
- Celsius
- Fahrenheit
- Kelvin

## Technologies Used
- Kotlin
- Android Studio
- XML for UI design

## Project Structure
- `MainActivity.kt` – contains the main application logic, category selection, input validation, and conversion functions
- `activity_main.xml` – contains the user interface layout of the app

## How the App Works
1. The user selects a conversion category.
2. The app updates the available units based on the selected category.
3. The user enters a value.
4. The user selects the source and target units.
5. When the Convert button is pressed, the app performs the conversion and displays the result.

## Input Validation
- Prevents empty input
- Allows signed numeric input
- Shows an error if currency value is negative
- Handles same-unit conversion correctly

## How to Run the Project
1. Open Android Studio.
2. Select **Open Project**.
3. Choose the `TravelCompanionApp` project folder.
4. Wait for Gradle sync to finish.
5. Start an emulator or connect an Android device.
6. Click the **Run** button in Android Studio.
7. The app will install and open on the selected device.

## Purpose of the App
This app was created as a student Android development project to demonstrate:
- Kotlin programming skills
- Android UI design using XML
- Event handling in Android
- Conversion logic implementation
- Input validation and error handling

## Future Improvements
- Add real-time exchange rates using an API
- Improve UI design with icons and better styling
- Add more travel-related conversion options
- Save previous conversion history

## Author
PAVANTEJA ALLA

## License
This project is developed for educational purposes.
