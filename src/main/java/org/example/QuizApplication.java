package org.example;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class QuizApplication {
    static final int NUMBER_OF_QUESTIONS = 5;
    static Quiz quiz = new Quiz();
    static User user;
    static Scanner scanner = new Scanner(System.in);

    static void addQuestions() {
        JsonFileReader jsonFileReader = new JsonFileReader();
        List<Map<String, Object>> mapList = jsonFileReader.getQuestionMap();

        for (Map<String, Object> currentMap : mapList) {
            quiz.addQuestion(new Question(
                    currentMap.get("text").toString(),
                    currentMap.get("correct").toString(),
                    ((List<?>)currentMap.get("answers")).stream().map(Object::toString).toArray(String[]::new)
            ));
        }
    }

    static void seeAnswers() {
        for (int i = 0; i < NUMBER_OF_QUESTIONS; i++) {
            Question currentQuestion = quiz.getQuestion(i);
            var userAnswer = currentQuestion.getPossibleAnswer(user.getAnswer(i));
            var correctAnswer = currentQuestion.getCorrectAnswer();

            if (userAnswer.equals(correctAnswer))
                System.out.print("\u001b[32m");
            else
                System.out.print("\u001b[31m");

            System.out.println("\nQuestion " + (i+1) + ": " + currentQuestion.getText());
            System.out.println("Your answer: " + userAnswer + "\nCorrect answer: " + correctAnswer);
            System.out.print("\u001b[0m");
        }
    }

    static void gameLoop() {
        quiz.shuffleQuestions(); // randomize

        // get first x random questions
        for (int i = 0; i < NUMBER_OF_QUESTIONS; i++) {
            Question currentQuestion = quiz.getQuestion(i); // get question
            currentQuestion.shuffleAnswers(); // randomize answers order
            System.out.println("\nQuestion " + (i+1) + " of " + NUMBER_OF_QUESTIONS +
                    ":\n----------------\n" + currentQuestion); // show question

            // get user response
            while (true) {
                System.out.print("Enter your answer: ");

                int response;
                try {
                    response = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    continue;
                }

                if (response >= 0 && response < currentQuestion.getPossibleAnswersSize()) {
                    user.addAnswer(response); // add answer to user answers for later use

                    // increment quiz score if correct answer
                    if (currentQuestion.getCorrectAnswer().equals(currentQuestion.getPossibleAnswer(response))) {
                        quiz.setScore(quiz.getScore() + 1);
                    }

                    break;
                }
            }
        }

        System.out.println("\nQuiz over!, your score is: " + quiz.getScore() + "/" + NUMBER_OF_QUESTIONS);

        System.out.print("Do you want to see the answers? (y/n) ");
        var response = scanner.nextLine();
        if (response.equals("y") || response.equals("yes") || response.equals("1"))
            seeAnswers();

        // update user total score
        user.setTotalScore(user.getTotalScore() + quiz.getScore());
        System.out.println(user);
    }

    public static void main(String[] args) {
        addQuestions(); // add questions to the quiz

        // register user
        System.out.print("Enter your name: ");
        user = new User(scanner.nextLine());
        System.out.println(user);

        System.out.print("Do you want to take a quiz? (y/n) ");
        while (true) {
            var response = scanner.nextLine();
            if (response.equals("n") || response.equals("no") || response.equals("0")) {
                System.out.println("Exiting...");
                break;
            } else if (response.equals("y") || response.equals("yes") || response.equals("1")) {
                System.out.println("Starting quiz...");
                gameLoop();

                // reset
                quiz.setScore(0);
                user.resetAnswers();
                System.out.print("Do you want to take another quiz? (y/n) ");
            } else {
                System.out.print("(y/n): ");
            }
        }
    }
}
