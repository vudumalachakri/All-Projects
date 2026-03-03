package pack1;
import java.lang;
public class Demo {

	public static void main(String[] args) {
		throw new BhanuException("Runtime bhanu issue occured");
	}
}
public class BhanuException extends RuntimeException {
	public BhanuException(String message) {
        super(message);
	}
}

