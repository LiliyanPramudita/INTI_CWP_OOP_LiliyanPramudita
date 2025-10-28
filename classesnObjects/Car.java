package classesnObjects;


public class Car {
    // Atribut (variabel anggota)
    private String brand; // Menyimpan merek mobil
    private String model; // Menyimpan model mobil
    private int year;     // Menyimpan tahun produksi mobil

    // Konstruktor berparameter untuk menginisialisasi objek Car
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Getter untuk mengambil nilai atribut brand
    public String getBrand() {
        return brand;
    }

    // Getter untuk mengambil nilai atribut model
    public String getModel() {
        return model;
    }

    // Getter untuk mengambil nilai atribut year
    public int getYear() {
        return year;
    }

    // Method untuk mengembalikan informasi lengkap mobil
    public String getCarInfo() {
        // Menggabungkan brand, model, dan year dalam satu string
        return brand + " " + model + " (" + year + ")";
    }
}