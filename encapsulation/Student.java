package encapsulation;

public class Student {
    // Atribut private
    private String name; // Menyimpan nama mahasiswa
    private int age;     // Menyimpan umur mahasiswa

    // Konstruktor
    // Digunakan untuk membuat objek Student baru dengan nilai awal name dan age
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}