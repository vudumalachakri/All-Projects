package pack1;

public sealed interface Vehicle permits Car,Bike {
	abstract void start();
	abstract void stop();

}
