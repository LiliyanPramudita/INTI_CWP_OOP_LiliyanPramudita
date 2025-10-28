package interfaceExample;

// Interface Payable untuk menentukan kontrak method getPaymentAmount()
interface Payable {
    double getPaymentAmount(); // Method abstrak untuk mendapatkan jumlah pembayaran
}

// Kelas Employee mengimplementasikan interface Payable
public class Employee implements Payable {

    //    Atribut   
    // Menyimpan nilai gaji karyawan
    private double salary;

    //    Konstruktor   
    // Konstruktor berparameter untuk menginisialisasi gaji
    public Employee(double salary) {
        this.salary = salary;
    }

    //    Method Getter   
    // Mengembalikan nilai gaji karyawan (pembayaran yang diterima)
    @Override
    public double getPaymentAmount() {
        return salary;
    }

    //    Method Setter (opsional)   
    // Mengatur ulang nilai gaji jika diperlukan
    public void setSalary(double salary) {
        this.salary = salary;
    }
}