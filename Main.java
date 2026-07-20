abstract class Vechile{
    String brand;
    int speed;

    Vechile(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }

    abstract void drive();

    void showDetails(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vechile{
    int doors;
    Car(String brand, int speed, int doors){
        super(brand,speed);
        this.doors=doors;
    }

    @Override
    void drive(){
        System.out.println("Very good driving...");
    }
}

class Plane extends Vechile{
    String company;
    int altitude;

    Plane(String brand, int speed, String company, int altitude){
        super(brand, speed);
        this.company = company;
        this.altitude = altitude;
    }

    @Override
    void drive(){
        System.out.println("Amazing control...");
    }
}

public class Main{
    public static void main(String[] args){
        Vechile V1=new Car("Mercedes",50,4);
        V1.drive();
        V1.showDetails();
        
        Vechile V2=new Plane("Boeing",420,"KQ",5000);
        V2.drive();
        V2.showDetails();
    }
}