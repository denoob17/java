package entities;

import java.util.ArrayList;
import java.util.List;

public class DataPool {

    private List<Questions> questions = new ArrayList<>();
    private List<Pointers> pointers = new ArrayList<>();

    // ---------- QUESTIONS ----------
    public void addQuestion(Questions q) {
        questions.add(q);
    }

    public List<Questions> getAllQuestions() {
        return questions;
    }

    public Questions findQuestionByNumber(int number) {
        for (Questions q : questions) {
            if (q.getNumber_question() == number) {
                return q;
            }
        }
        return null;
    }

    // ---------- POINTERS ----------
    public void addPointer(Pointers p) {
        pointers.add(p);
    }

    public List<Pointers> getAllPointers() {
        return pointers;
    }

    public Pointers findPointerByStudent(int studentId) {
        for (Pointers p : pointers) {
            if (p.getStudentId() == studentId) {
                return p;
            }
        }
        return null;
    }

}
