package pack1;

public sealed class Car implements Vehicle permits SportsCar{

	@Override
	public void start() {
		System.out.println("Car Started");
		
	}

	@Override
	public void stop() {
		System.out.println("Car Stopped");
		
	}
	

}
