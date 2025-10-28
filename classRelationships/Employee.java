package classRelationships;

public class Employee extends Person {

    // Konstruktor memanggil konstruktor dari kelas induk (Person)
    public Employee(String name) {
        super(name);
    }
}