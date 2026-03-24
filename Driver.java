public class Driver { 
 private Car car;  // Has-A relationship
 
 public Driver(Car car) {  //dibuatna constructor untuk menerima objek Car
 System.out.println("Driver is created."); 
 this.car = car;
 } 
 
 public void driving() { 
 System.out.println("Driver is driving."); 
 System.out.println("Using a car that has " + car.numWheel + " wheels.");  
 } 
}
