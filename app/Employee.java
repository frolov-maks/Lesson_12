package app;

public class Employee {
    private String name;
    private String pos;
    private String email;
    private String phone;
    private int age;

    public Employee(String name, String pos, String email, String phone, int age) {
        this.name = name;
        this.pos = pos;
        this.email = email;
        this.phone = phone;
        this.age = age;
    }
    public String getNamename() {
        return name;
    }
    public String getPos() {
        return pos;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    public int getAgeage() {
        return age;
    }
    public void printInfo() {
        System.out.println("Ім'я та Фамілія: " + name);
        System.out.println("Посада: " + pos);
        System.out.println("Email: " + email);
        System.out.println("Телефон: " + phone);
        System.out.println("Вік: " + age);
    }
}