package polymorphism;

// Subclass Rectangle (turunan dari Shape)
public class Rectangle extends Shape {
    //     Atribut    
    // Menyimpan nilai lebar dan tinggi persegi panjang
    private double width;
    private double height;

    //     Konstruktor    
    // Konstruktor untuk menginisialisasi lebar dan tinggi
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    //     Method Override    
    // Menghitung luas persegi panjang dengan rumus: lebar × tinggi
    @Override
    public double getArea() {
        return width * height;
    }

    //     Getter & Setter    
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
