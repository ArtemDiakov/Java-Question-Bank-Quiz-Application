# Java Question Bank Quiz Application

A menu-driven Java quiz application for creating, managing and taking quizzes from question banks.

This project was developed for the CS12320 Programming Using an Object-Oriented Language module at Aberystwyth University.

## Overview

The application provides separate teacher and student workflows through a text-based command-line interface.

Teachers can create question banks, add questions, remove questions, list question banks and write question bank data to a text file. Students can select a question bank, take a quiz, move between questions, end the quiz early and view their results.

## Features

- Teacher and student menus
- Create question banks linked to module identifiers
- Add single-choice questions
- Add fill-in-the-blank questions
- Remove questions from a question bank
- List question banks and questions
- Start a quiz from a selected question bank
- Choose how many questions to answer
- Randomised question order
- Move forwards and backwards during a quiz
- End quiz early and display score, unanswered questions and elapsed time
- Write question bank data to a text file

## Technologies Used

- Java
- Java Collections Framework
- IntelliJ IDEA
- Command-line interface

## Main Classes

- `QuizApplication` – main menu system and quiz flow
- `Question` – represents a quiz question
- `QuestionBank` – stores a collection of questions
- `QuestionBankRegistry` – stores all question banks
- `QuestionType` – defines supported question types
- `ModuleIdentifier` – tracks module identifiers
- `BankIdentifier` – tracks question bank identifiers for modules

## Running the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/ArtemDiakov/Java-Question-Bank-Quiz-Application.git

2. Open the project in IntelliJ IDEA or another Java IDE.
3. Compile the source files in the src folder.
4. Run QuizApplication.

## Sample Data

The repository includes question_banks.txt as an example of the text-file format produced by the application.

## Notes

This was an early university OOP project focused on Java fundamentals, menu-driven interaction, object modelling, collections and basic file output.
