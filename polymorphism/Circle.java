package polymorphism;

// Subclass Circle (turunan dari Shape)
public class Circle extends Shape {
    //     Atribut    
    // Menyimpan nilai jari-jari lingkaran
    private double radius;

    //     Konstruktor    
    // Konstruktor untuk menginisialisasi nilai radius
    public Circle(double radius) {
        this.radius = radius;
    }

    //     Method Override    
    // Menghitung luas lingkaran dengan rumus: π × r²
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    //     Getter & Setter    
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
