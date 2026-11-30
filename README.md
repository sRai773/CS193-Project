# CS193 Soccer Referee Assistant - MyRef

A Java Program that helps Soccer Referees practice basic fundamental skills to be better.

## The Problem

Whenever I observe amateur soccer referees they don't always know what they're doing. For example, at my little brother's soccer games the ref will get caught not knowing which call to give. This situation always gets me thinking what I can do to make it easier for them to officiate.

## How It Works

A program that has a menu which leads to all the different screens needed. For instance, Rules screen which has all the guides and rules for the user to read and memorize. Next, the Practice Screen that gives user Scenarios and lets them practice their skills. Next, Quiz screen which lets the user test their knowledge. Lastly, the progress screen that lets the user see their progress through the quiz scores.

## Diagrams
(Screenshot 2026-11-01 175256) (CS193 MVP matrix.pdf)

## Video Demo

https://www.youtube.com/watch?v=4dsCxqbt5rU

## Project Goal

The goal of MyRef is to help new soccer referees improve their knowledge of soccer rules, practice making correct decisions, and make sure their officiating is as accurate as possible.

## Tech Stack

- **Language:** Java.
- **Libraries:** Java libraries like Scanner and ArrayList.
- **Development tools:** Used IntelliJ.
- **Visual Graph:** Used Java Swing and GUI.
- **External tools:** No API's but store data in txt files.

## MVP Features

- [x] Create a main menu.
- [x] Create a soccer rules guide.
- [x] Add practice scenarios.
- [x] Create randomized quizzes without repeated questions.
- [x] Display quiz scores and progress.
- [X] Display saved quiz scores in the progress screen.

## Setup

## Step 1: Clone the repository

```bash
git clone https://github.com/sRai773/CS193-Project.git
```

## Step 2: Enter the project directory

```bash
cd CS193-Project
```

## Step 3: Compile the Java files

```bash
javac -d out src/*.java
```

## Step 4: Run the program

```bash
java -cp out Main
```
```

OR the user can open the project in IntelliJ and run the file Main.java in there.


## Sample input

Welcome to MyRef
1: Rules Guide
2: Practice
3: Quiz
4: Progress
5: Exit

Soccer Rules
1: Offside
2: Handball
3: Yellow Card
4: Red Card
5: Penalty
6: Throw in
7: Back to Main Menu

Practice Questions
1: Offside questions
2: Handball questions
3: Yellow Card questions
4: Penalty questions
5: Back to Main Menu


## Sample output

-- output from the quiz section:
Quiz results
Score 2/5 - Percent: 40%


## Usage

Select an option from the main menu.
Choose Rules to review soccer rules.
Choose Practice to view referee scenarios.
Choose Quiz to answer mc questions.
Choose Progress to view your quiz scores.

## Schedule features, Roadmap

- [ ] Add more advanced ref scenarios.
- [X] Show improvement over time in a graphic.
- [X] Have multiple difficulty levels.
- [ ] Permanently save quiz scores.

## Author

Shaurya Rai, CS193
