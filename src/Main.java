//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import entities.Questions;
import entities.User;
import entities.Pointers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        User user = new User(1, "denounce", "denoob@mail.com");

        Questions question = new Questions(
                1,
                "What is Java?",
                "Programming language"
        );

        Pointers pointers = new Pointers(1, 85);

        System.out.println(user);
        System.out.println(question);
        System.out.println(pointers);

        List<Object> data = new ArrayList<>();
        data.add(user);
        data.add(question);
        data.add(pointers);

        System.out.println("\nDATA LIST:");
        for (Object obj : data) {
            System.out.println(obj);
        }

        List<Pointers> results = new ArrayList<>();
        results.add(new Pointers(1, 70));
        results.add(new Pointers(2, 95));
        results.add(new Pointers(3, 60));

        System.out.println("\nSorted by points:");
        results.stream()
                .sorted(Comparator.comparing(Pointers::getPoints).reversed())
                .forEach(System.out::println);

        System.out.println("\nFind student with id = 2:");
        results.stream()
                .filter(r -> r.getStudentId() == 2)
                .forEach(System.out::println);
    }
}
