package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quiz {
    private List<Question> _questions = new ArrayList<Question>();
    private int _score = 0;

    public void addQuestion(Question question) {
        _questions.add(question);
    }

    public void shuffleQuestions() {
        Collections.shuffle(_questions);
    }

    public Question getQuestion(int index) {
        return _questions.get(index);
    }

    public int getScore() {
        return _score;
    }

    public void setScore(int score) {
        _score = score;
    }
}
