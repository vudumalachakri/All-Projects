package pack1;

public final class Bike implements vehicle{
    @Override
    public void start() {
        System.out.println("Bike is Started");
    }

    @Override
    public void stop() {
        System.out.println("Bike Stopped");
    }
}
