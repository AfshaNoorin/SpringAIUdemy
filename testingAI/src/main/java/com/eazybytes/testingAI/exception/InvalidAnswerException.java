package com.eazybytes.testingAI.exception;

public class InvalidAnswerException extends RuntimeException {
    public InvalidAnswerException(String question, String answer) {
        super("Invalid answer: " + answer+" for the Question "+question);
    }
}
