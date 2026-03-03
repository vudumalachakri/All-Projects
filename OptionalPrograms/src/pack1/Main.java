package pack1;

import java.util.Optional;

public class Main {

	public static void main(String[] args) {
		//Optional<String> opt = Optional.ofNullable("Hello World");
		//opt.ifPresent(str-> System.out.println(str));
		/*
		Optional<String> opt = Optional.ofNullable("hello World");
		if(opt.isPresent()) {
			String str = opt.get();
			System.out.println(str);
		}
		*/
		Optional<Character> opt = Optional.ofNullable(null);
		Character result = opt.orElse('_');
		System.out.println(result);
		

	}

}
