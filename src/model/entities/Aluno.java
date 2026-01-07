package model.entities;

public class Aluno implements Comparable<Aluno> {

    private String name;
    private Double grade;

    public Aluno(String name, Double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    @Override
    public int compareTo(Aluno o) {
        return grade.compareTo(o.getGrade());
    }

    @Override
    public String toString() {
        return name + ", " + grade;
    }
}
