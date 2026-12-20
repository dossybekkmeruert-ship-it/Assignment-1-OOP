package library;

public class Librarian {
    private String name;
    private double salary;
    private int experience;

    public Librarian() {
        this("Unknown", 0, 0);
    }

    public Librarian(String name, double salary,
                     int experience) {
        this.name = name;
        setSalary(salary);
        setExperience(experience);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary!");
        }
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience >= 0) {
            this.experience = experience;
        } else {
            System.out.println("Invalid experience!");
        }
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void increaseSalary(double percent) {
        if (percent > 0) {
            this.salary += salary * percent / 100;
        }
    }
}
