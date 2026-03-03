package pack1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Base64;

public class Main {

	public static void main(String[] args) throws Exception{
		/*
		String str = "java8 has more features";
		byte[] bytes = str.getBytes();
		Base64.Encoder encoder = Base64.getEncoder();
		String encoded = encoder.encodeToString(bytes);
		System.out.println(encoded);
		System.out.println("=====================================");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] decoded= decoder.decode(encoded);
		String encodedString = new String(decoded);
		System.out.println(encodedString);	
		*/
		/*
		String imagepath ="C:\\Users\\vudum\\Downloads\\tata.jpeg";
		FileInputStream fis  = new FileInputStream(imagepath);
		byte[] b = new byte[(int) imagepath.length()];
		fis.read(b);
		fis.close();
		Base64.Encoder encoder = Base64.getEncoder();
		String encoded = encoder.encodeToString(b);
		System.out.println(encoded);
		System.out.println("=====================");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] bytes = decoder.decode(encoded);
		String imagepath2 = "C:\\Users\\vudum\\Downloads\\tata2.jpeg";
		FileOutputStream fos = new FileOutputStream(imagepath2);
		fos.write(bytes);
		fos.close();
		System.out.println("Concerted to image");
		*/
		/*
		
		String str = "java8 has more features";
		byte[] bytes = str.getBytes();
		Base64.Encoder encoder = Base64.getEncoder();
		String encoded =encoder.encodeToString(bytes);
		System.out.println(encoded);
		System.out.println("===========================================");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] b = decoder.decode(encoded);
		String decodeString = new String(b);
		System.out.println(decodeString);
		*/
		/*
		String imagepath = "C:\\Users\\vudum\\Downloads\\buddha.jpg";
		FileInputStream fis = new FileInputStream(imagepath);
		byte[] a = new byte[(int) imagepath.length()];
		fis.read(a);
		fis.close();
		Base64.Encoder encoder = Base64.getEncoder();
		String encoded = encoder.encodeToString(a);
		System.out.println(encoded);
		System.out.println("==============================================");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] bytes = decoder.decode(encoded);
		String imagepath2 = "C:\\Users\\vudum\\Downloads\\buddha2.jpg";
		FileOutputStream fos = new FileOutputStream(imagepath2);
		fos.write(bytes);;
		fos.close();	
		System.out.println("Decoded to original image");
		*/
		/*
		String str = "Java 8 has more features";
		byte[] bytes = str.getBytes();
		Base64.Encoder encoder = Base64.getEncoder();
		String encoded = encoder.encodeToString(bytes);
		System.out.println(encoded);
		System.out.println("================================");
		Base64.Decoder decoder = Base64.getDecoder();
		byte[] decoded = decoder.decode(encoded);
		String decodedString = new String(decoded);
		System.out.println(decodedString);
		*/
		/*
		String imagepath = "C:\\Users\\vudum\\Downloads\\buddha4.JPG";
		byte[] bytes = new byte[(int) imagepath.length()];
		FileInputStream fis = new FileInputStream(imagepath);
		fis.read(bytes);
		fis.close();
		Base64.Encoder encoder =Base64.getEncoder();
		String encoded = encoder.encodeToString(bytes);
		System.out.println(encoded);
		System.out.println("=============================================");
		Base64.Decoder decoder = Base64.getDecoder();
		String imagepath2 = "C:\\Users\\vudum\\Downloads\\buddha5.JPG";
		FileOutputStream fos = new FileOutputStream(imagepath2);
		byte[] bytess = decoder.decode(encoded);
		fos.write(bytess);
		fos.close();
		System.out.println("Original image is restored");
		*/
		
		
	}
}
