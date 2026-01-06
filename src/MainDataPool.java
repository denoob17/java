import entities.DataPool;
import entities.Pointers;
import entities.Questions;

public class MainDataPool {

    public static void main(String[] args) {

        DataPool pool = new DataPool();

        pool.addQuestion(new Questions(1, "What is OOP?", "Object Oriented Programming"));
        pool.addQuestion(new Questions(2, "What is class?", "Blueprint of object"));

        pool.addPointer(new Pointers(101, 85));
        pool.addPointer(new Pointers(102, 92));

        System.out.println(pool.getAllQuestions());
        System.out.println(pool.getAllPointers());
    }
}
