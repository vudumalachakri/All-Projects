package pack1;

public sealed class Car implements vehicle permits SportsCar{
    @Override
    public void start(){
        System.out.println("car Started");
    }

    @Override
    public void stop() {
        System.out.println("car Stopped");
    }
}
