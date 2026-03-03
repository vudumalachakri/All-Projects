package pack1;

public class Main {

	public static void main(String[] args) {
		Main main = new Main();
		String str =main.write();
		System.out.println(str);	
	}
	private String write() {
		return """
				This is java 17
				Feature
				""";
	}
}