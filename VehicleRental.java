import java.util.*;

class Vehicle{
    int reg_num;
    String brand;
    double rent;

    Vehicle(){
        this.reg_num = 000000000;
        this.brand = "Audi";
        this.rent = 100;
        
    }

    Vehicle(int reg_num, String brand,double rent){
        this.reg_num = reg_num;
        this.brand = brand;
        this.rent = rent;
    }

    Vehicle(Car other){
        this.reg_num = other.reg_num;
        this.brand = other.brand;
        this.rent = other.rent;
        
        
    }

    double rentForDays(int days){
        return days * rent;
    }



}

class Car extends Vehicle{
    boolean hasAC;
    int seats;
    int days;

    Car(){
        super();
        hasAC = false;
        seats = 4;
        days = 5;
    }

    Car(int reg_num, String brand, double rent){
        super(reg_num, brand, rent);
        hasAC = true;
        seats = 4;
        days = 11;
        
    }

    Car( Car other){
        super(other);
        hasAC = true;
        seats = 4;
        days = 11;

    }

    void rentCalculate(){
        double amtt = rentForDays(days);
        if (hasAC){
            System.out.println("Rent: " + ((amtt + (amtt * 0.10)) + " for " + days));
        }
        else{
            System.out.println("Rent: " + (amtt + " for " + days));
        }

    }


}


public class  VehicleRental{
    public static void main(String[] args){
        System.out.println("Object 1 = 'placeholder entries'");
        Car c1 = new Car();
        c1.rentCalculate();

        System.out.println("Object 2 = 'fully specified'");
        Car c2 = new Car(1122334455, "BMW", 700);
        c2.rentCalculate();
        
        
        System.out.println("Object 3 = 'clones of existing entries'");
        c2.reg_num=1122334456;
        Car c3 = new Car(c2);
        c3.rentCalculate();


    }
}