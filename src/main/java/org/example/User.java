package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String _name;
    private List<Integer> _answers = new ArrayList<Integer>();
    private int _totalScore = 0;

    public User(String name) {
        _name = name;
    }

    public void addAnswer(int answer) {
        _answers.add(answer);
    }

    public int getAnswer(int index) {
        return _answers.get(index);
    }

    public void resetAnswers() {
        _answers.clear();
    }

    public int getTotalScore() {
        return _totalScore;
    }

    public void setTotalScore(int totalScore) {
        _totalScore =  totalScore;
    }

    public String toString() {
        return "\n----------------------\nUser: " + _name +
                "\nTotal Score: " + _totalScore + "\n----------------------\n";
    }
}
