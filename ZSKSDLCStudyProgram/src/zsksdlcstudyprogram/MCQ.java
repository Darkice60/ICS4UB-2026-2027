/*
Darkice60
Dec 7, 2026
This file defines the MCQ class which contains a multiple choice question, 
feedback, the possible answers, and the correct answer index
*/
package zsksdlcstudyprogram;

import java.util.Arrays;

/**
 * This class defines a M/C question
 * It defines its question, feedback, the possible answers, 
 * and the correct answer index
 * It contains a constructor, Accessors & Mutators
 * equals(), clone(), and a toString()
 * @author Darkice60
 */
public class MCQ {
    /**
     * The actual MCQ
     */
    private String question;
    
    /**
     * The feedback for a wrong answer
     */
    private String feedback;
    
    /**
     * The array containing 4 possible answer Strings
     */
    private String[] answers;
    
    /**
     * The index of the array where the correct answer is
     */
    private int correctIndex;
    
    /**
     * Base constructor for MCQ
     * @param question The MC question
     * @param feedback The feedback for a wrong answer
     * @param answers The possible answers
     * @param correctIndex The index of the array where the correct answer is
     */
    public MCQ(String question, String feedback, String[] answers, int correctIndex) {
        this.question = question;
        this.feedback = feedback;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }
    
    /**
     * Accessor for question
     * @return the question String
     */
    public String getQuestion() {
        return question;
    }
    
    /**
     * Mutator for question
     * @param question the new question String
     */
    public void setQuestion(String question) {
        this.question = question;
    }
    
    /**
     * Accessor for feedback
     * @return the feedback String
     */
    public String getFeedback() {
        return feedback;
    }
    
    /**
     * Mutator for feedback
     * @param feedback the new feedback String
     */
    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    /**
     * Accessor for answers
     * @return the answers array
     */
    public String[] getAnswers() {
        return answers.clone();
    }
    
    /**
     * Mutator for answers
     * @param answers the new answers array
     */
    public void setAnswers(String[] answers) {
        this.answers = answers;
    }
    
    /**
     * Accessor for correctIndex
     * @return the correctIndex int
     */
    public int getCorrectIndex() {
        return correctIndex;
    }
    
    /**
     * Mutator for correctIndex
     * @param correctIndex the new correctIndex int
     */
    public void setCorrectIndex(int correctIndex) {
        this.correctIndex = correctIndex;
    }
    
    /**
     * Clone method for MCQ
     * @return a clone of the object
     */
    public MCQ clone() {
        return new MCQ(question, feedback, answers, correctIndex);
    }
    
    /**
     * Equals method for MCQ
     * @param obj an object to compare
     * @return if the obj is equal to the MCQ
     */
    public boolean equals(Object obj) {
        if (!(obj instanceof MCQ)) {
            return false;
        }
        MCQ mcq = (MCQ)obj;
        return mcq.getQuestion().equals(question) && mcq.getFeedback().equals(feedback) 
                && Arrays.equals(answers, mcq.getAnswers()) && correctIndex == mcq.getCorrectIndex();
    }
    
    /**
     * toString method for MCQ
     * @return the String representation of the MCQ
     */
    @Override
    public String toString() {
        return "MCQ{" + "question=" + question + ", feedback=" + feedback + ", answers=" + answers + ", correctIndex=" + correctIndex + '}';
    }
    
}