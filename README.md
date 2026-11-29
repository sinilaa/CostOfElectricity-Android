**# Cost of Electricity Calculator

## Description

This is a simple Android application that calculates the total cost of electricity based on electricity consumption, electricity price, and VAT percentage.

The user enters their electricity consumption in kWh and adjusts the electricity price using a Slider. The application automatically calculates the electricity cost and adds VAT to display the final payment.

## Calculations

The electricity cost and final payment are calculated using the following formulas:

- **Electricity cost:** consumption (kWh) * price (€/kWh)
- **VAT amount:** electricity cost * (VAT percentage / 100)
- **Total payment:** electricity cost + VAT amount

The electricity price is rounded to two decimal places before the calculation.

The application uses two VAT options:

- **24% VAT:** Normal VAT rate.
- **10% VAT:** Reduced VAT rate, selected using a Checkbox.

## Input validation

If the consumption input is empty or contains a non-numeric value, the application uses 0 as the consumption value.

## Technologies used

- Kotlin
- Android Studio
- Jetpack Compose
- Material 3

## Running the application

1. Clone the repository.
2. Open the project in Android Studio.
3. Wait for Gradle to sync the project.
4. Connect an Android phone with USB debugging enabled, or start an Android emulator.
5. Click the Run button in Android Studio to launch the application.**
