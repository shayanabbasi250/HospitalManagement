# Hospital Management System

## About the Project

This project is a Hospital Management System developed with Java for the Advanced Programming course.

The program is designed to manage patients, doctors, departments, appointments and hospital billing. The user interface is created using Java Swing and the information is stored in an SQLite database.

## Features

The main features of the program are:

- Adding, editing and removing patients and you can search them in ui
- Adding, editing and removing doctors and you can search them in ui
- Managing hospital departments
- Assigning patients and doctors to departments
- Discharging patients and removing doctors
- Scheduling normal and emergency appointments
- Completing and cancelling appointments
- Managing patient balance and you can charge patient balance
- Creating and paying bills
- Viewing hospital revenue
- In the dashboard you can see number of patients and doctors in hospital
- Saving and loading information using SQLite

## Project Structure

The project is divided into different packages to keep different responsibilities separate.

### model

Contains the main classes and business logic of the program, such as:

- Person
- Patient 
- Doctor
- Department
- Appointment
- Bill
- Hospital

### ui

Contains the graphical user interface of the program. Swing is used for the main frame, panels and dialogs.

### database

Contains the classes used for working with the SQLite database, including database connection, initialization, DAO classes and HospitalLoader.

### util

Contains utility classes used by the program, such as logging.

## Database

SQLite is used to store the program data.

The database file is:

`hospital.db`

The required database tables are created when the program starts.

The project uses the SQLite JDBC driver:

`sqlite-jdbc-3.53.2.1.jar`

The library is available in the `lib` folder.

## Requirements

- Java 8
- NetBeans IDE 8.0.2
- SQLite JDBC Driver

## How to Run

1. Extract the project ZIP file.
2. Open the project using NetBeans IDE 8.0.2.
3. Make sure the SQLite JDBC library is available in the `lib` folder.
4. Build the project.
5. Run the main class: `HospitalManagement.main.HospitalManagement`

The database will be initialized automatically when the application starts.

## Login Information

This project does not have a login system, so there is no default username or password.

## Version Control

Git was used during the development of this project. Different stages of the project were saved using separate commits.