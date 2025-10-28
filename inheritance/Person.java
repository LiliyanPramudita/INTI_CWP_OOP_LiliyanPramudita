package inheritance;

public class Person {
    // Atribut private
    private String name; // Nama yang dimiliki orang
    private int age;     // Umur yang dimiliki orang

    // Konstruktor
    // Digunakan untuk membuat objek Person baru
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter dan Setter
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getInfo() {
        return name + " (" + age + " years old)";
    }
}