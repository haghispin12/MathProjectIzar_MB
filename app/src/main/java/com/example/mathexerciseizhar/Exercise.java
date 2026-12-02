package com.example.mathexerciseizhar;

import android.widget.Toast;

import java.util.Random;

public class Exercise {
    private int num1;
    private int num2;
    private int result;
    private int x;
    private int gameScore=0;

    public int getNum1() {
        return num1;
    }

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public int getNum2() {
        return num2;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int getResult() {
        return result;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public int getGameScore() {
        return gameScore;
    }

    public void setGameScore(int gameScore) {
        this.gameScore = gameScore;
    }


    public void generateTill20() {
        Random r = new Random();
        num1 = r.nextInt(11) + 10;
        Random r1 = new Random();
        num2 = r1.nextInt(10);
        x=2;
    }

    public void generateMulti() {
        Random r = new Random();
        num1 = r.nextInt(10);
        Random r1 = new Random();
        num2 = r1.nextInt(10);
        x=1;
    }
    public void generateChallengeNumbers() {
        Random r = new Random();
        num1 = r.nextInt(90) + 10;
        Random r1 = new Random();
        num2 = r1.nextInt(10);
        x=3;
    }
    public boolean checkAnswer(int useranswer) {
        result = num1 * num2;
        if (useranswer == result) {
            if (x == 1)
                gameScore += 5;
            else if (x == 2)
                gameScore += 10;
            else if (x == 3)
                gameScore += 20;
            return true;
        } else
            return false;
    }
}