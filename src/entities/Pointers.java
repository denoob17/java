package entities;

public class Pointers {

    private int studentId;
    private int points;

    public Pointers() {
    }

    public Pointers(int studentId, int points) {
        this.studentId = studentId;
        this.points = points;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    @Override
    public String toString() {
        return "Pointers{" +
                "studentId=" + studentId +
                ", points=" + points +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Pointers that = (Pointers) o;
        return studentId == that.studentId;
    }

    @Override
    public int hashCode() {
        return studentId;
    }
}
