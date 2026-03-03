package pack1;

public sealed interface vehicle permits Car,Bike {
    abstract void start();
    abstract void stop();
}
