package org.example;

import java.util.Scanner;

public class QuizApplication {
    static Quiz quiz = new Quiz();
    static User user;
    static Scanner scanner = new Scanner(System.in);

    static void addQuestions() {
        quiz.addQuestion(new Question(
                "q1 text",
                "ans2",
                "ans1", "ans2", "ans3", "ans4"
        ));
        quiz.addQuestion(new Question(
                "q2 text",
                "ans1",
                "ans1", "ans2", "ans3", "ans4"
        ));
        quiz.addQuestion(new Question(
                "q3 text",
                "ans4",
                "ans1", "ans2", "ans3", "ans4"
        ));
        quiz.addQuestion(new Question(
                "q4 text",
                "ans2",
                "ans1", "ans2", "ans3", "ans4"
        ));
        quiz.addQuestion(new Question(
                "q5 text",
                "ans3",
                "ans1", "ans2", "ans3", "ans4"
        ));
    }

    static void seeAnswers() {
        for (int i = 0; i < 5; i++) {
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

        // get first 5 random question
        for (int i = 0; i < 5; i++) {
            Question currentQuestion = quiz.getQuestion(i); // get question
            currentQuestion.shuffleAnswers(); // randomize answers order
            System.out.println("\nQuestion " + (i+1) + ":\n------------\n" + currentQuestion); // show question

            // get user response
            while (true) {
                System.out.print("Enter your answer: ");
                var response = scanner.nextLine();
                if (response.equals("0") || response.equals("1") || response.equals("2") || response.equals("3")) {
                    int responseInt = Integer.parseInt(response);
                    user.addAnswer(responseInt); // add answer to user answers for later use

                    if (currentQuestion.getCorrectAnswer().equals(currentQuestion.getPossibleAnswer(responseInt))) {
                        quiz.setScore(quiz.getScore() + 1); // increment quiz score
                    }

                    break;
                }
            }
        }

        System.out.println("\nQuiz over!, your score is: " + quiz.getScore() + "/5");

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

                // reset quiz
                quiz.setScore(0);
                user.resetAnswers();
                System.out.print("Do you want to take another quiz? (y/n) ");
            } else {
                System.out.print("(y/n): ");
            }
        }
    }
}
