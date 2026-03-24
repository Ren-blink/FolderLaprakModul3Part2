public class DrivingApp { 
 public static void main(String[] args) { 
 Car myCar = new Car(); // Membuat objek Car
 Driver miki = new Driver(myCar); // Membuat objek Driver dengan mengirimkan objek Car
 miki.driving(); 
 } 
}
