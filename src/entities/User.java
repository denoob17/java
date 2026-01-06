package entities;

public class User extends Person {

    private String email;

    public User(int id, String name, String email) {
        super(id, name);   // вызываем конструктор Person
        this.email = email;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
