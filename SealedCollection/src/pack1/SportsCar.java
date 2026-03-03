package pack1;

public final class SportsCar extends Car{
    @Override
    public void start() {
        System.out.println("SportsCar Started");
    }

    @Override
    public void stop() {
        System.out.println("Sports Car Stopped");
    }
}
