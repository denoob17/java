//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import entities.Questions;
import entities.User;
import entities.Pointers;

public class Main {

    public static void main(String[] args) {

        User user = new User();
        user.setId(1);
        user.setName("Daniel");
        user.setEmail("daniel@mail.com");

        Questions question = new Questions();
        question.setNumber_question(1);
        question.setQuestion("What is Java?");
        question.setAnswer("Programming language");

        Pointers pointers = new Pointers();
        pointers.setStudentId(1);
        pointers.setPoints(85);

        System.out.println(user);
        System.out.println(question);
        System.out.println(pointers);
    }
}