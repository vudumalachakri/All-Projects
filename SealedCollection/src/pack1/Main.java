package pack1;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.stop();
        Bike bike = new Bike();
        bike.start();
        bike.stop();
        SportsCar sportscar = new SportsCar();
        sportscar.start();
        sportscar.stop();
    }

}
