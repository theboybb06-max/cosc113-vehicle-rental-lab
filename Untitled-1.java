/*
Reflection
1.)Private fields protect an object’s data from outside access, so the class controls how it’s changed (encapsulation).

2.)If Car’s constructor doesn’t call super, Java inserts a call to Vehicle’s no-argument constructor, which causes a compile error if Vehicle doesn’t have one.

3.)this.type is Car’s own field, while super.type is the hidden type field inherited from Vehicle.
*/









class Vehicle {
    private String brand;
    private int year;
    private int speed;
    
    String type = "Vehicle";
    
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.speed = 0; 
    }
    
   
    public String getBrand() {
        return brand;
    }
    
    public int getYear() {
        return year;
    }
    
    public int getSpeed() {
        return speed;
    }
    
    
    public void setSpeed(int speed) {
        if (speed < 0) {
            System.out.println("Invalid speed rejected.");
        } else {
            this.speed = speed;
        }
    }
    
    
    public void describe() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }
    
   
    public void accelerate(int amount) {
        if (amount > 0) {
            speed += amount;
        }
    }
}

class Car extends Vehicle {
    
    private int doors;
    
   String type = "Car";
    
    
    public Car(String brand, int year, int doors) {
        super(brand, year); 
        setDoors(doors); 
    }
    
    @Override
    public void describe() {
        super.describe(); 
        System.out.println("Doors: " + doors);
    }
    
    public void showTypes() {
        System.out.println("Type: " + type + " | Parent type: " + super.type);
    }
    
    public int getDoors() {
        return doors;
    }
    
    public void setDoors(int doors) {
        if (doors == 2 || doors == 4) {
            this.doors = doors;
        } else {
            System.out.println("Invalid doors value rejected.");
        }
    }
}

class ElectricCar extends Car {
    private int batteryLevel;
    
  
    public ElectricCar(String brand, int year, int doors, int batteryLevel) {
        super(brand, year, doors); 
        
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        } else {
            this.batteryLevel = 100; 
        }
    }
    
  
    @Override
    public void accelerate(int amount) {
        super.accelerate(amount); 
        if (amount > 0) {
            batteryLevel = Math.max(0, batteryLevel - 1); 
        }
    }
    
    
    @Override
    public void describe() {
        super.describe(); 
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
    
    public int getBatteryLevel() {
        return batteryLevel;
    }
    
    public void setBatteryLevel(int batteryLevel) {
        if (batteryLevel >= 0 && batteryLevel <= 100) {
            this.batteryLevel = batteryLevel;
        }
    }
}

public class VehicleManagementSystem {
    public static void main(String[] args) {
        System.out.println("Car ");
        Car car = new Car("Toyota", 2022, 4);
        car.describe();
        car.showTypes();
        car.accelerate(20);
        System.out.println("Speed after acceleration: " + car.getSpeed());
        
        
        System.out.println(" Electric Car");
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 80);
        electricCar.describe();
        electricCar.showTypes();
        System.out.println("Initial battery level: " + electricCar.getBatteryLevel());
        electricCar.accelerate(30);
        System.out.println("Speed after acceleration: " + electricCar.getSpeed());
        System.out.println("Battery level after acceleration: " + electricCar.getBatteryLevel());
        
       
        System.out.println(" Testing Validation ");
        car.setSpeed(-10); 
        
        
        car.setDoors(3); 
        
       
    }
}
