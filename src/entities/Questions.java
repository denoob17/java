package entities;

public class Questions {
    public Questions() {
    }

    private int number_question;
    private String question;
    private String answer;
    public Questions(int number_question, String question, String answer) {
        this.number_question = number_question;
        this.question = question;
        this.answer = answer;

    }
    public int getNumber_question() {

        return number_question;
    }
    public void setNumber_question (int number_question){

        this.number_question = number_question;
    }
    public String getQuestion(){
        return question;
    }
    public void setQuestion(String question) {

        this.question = question;
    }
    public String getAnswer() {

        return answer;
    }
    public void setAnswer(String answer) {

        this.answer=answer;
    }
    public String toString() {
        return number_question + ". " + question + "   " + answer;
    }
}
