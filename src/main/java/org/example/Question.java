package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Question {
    private String _text;
    private String _correctAnswer;
    private List<String> _possibleAnswers =  new ArrayList<String>();

    public Question(String text, String  correctAnswer, String ...possibleAnswers) {
        _text = text;
        _correctAnswer = correctAnswer;
        Collections.addAll(_possibleAnswers, possibleAnswers);
    }

    public String getText() {
        return _text;
    }

    public String getCorrectAnswer() {
        return _correctAnswer;
    }

    public String getPossibleAnswer(int index) {
        return _possibleAnswers.get(index);
    }

    public int getPossibleAnswersSize() {
        return _possibleAnswers.size();
    }

    public void shuffleAnswers() {
        Collections.shuffle(_possibleAnswers);
    }

    public String toString() {
        String result = "";
        result += _text + "\n";
        for (int i = 0; i < _possibleAnswers.size(); i++) {
            result += i + ". " + _possibleAnswers.get(i) + "\n";
        }
        return result;
    }
}
