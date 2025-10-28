package classRelationships;


public class Person {
    private String name; // atribut yang dimiliki berupa nama orang

    // Konstruktor untuk menginisialisasi nama
    public Person(String name) {
        this.name = name;
    }

    // Method getter untuk mengambil nama orang
    public String getName() {
        return name;
    }
}