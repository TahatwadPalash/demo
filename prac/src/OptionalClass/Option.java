package OptionalClass;

import java.util.Optional;

public class Option {

	public static void main(String[] args) {

		// TODO Auto-generated method stub

		// System.out.println(str.length());

		String str = "pala";
		int str1 = 0;

	
		String s = null;

		//System.out.println(s.length());
		try {
			str1 = str.length();
			Optional<Integer> opt = Optional.of(str1);

			System.out.println("optttttt " + opt);

		} catch (Exception e) {
			System.out.println(e);
		}

		// System.out.println("option of " + opt);
		Optional optnull = Optional.ofNullable(str1);

		System.out.println("option nullable " + optnull);

		System.out.println(optnull.isPresent());
		System.out.println("hello");
		
		System.out.println("=========================");
	
		try {
		String ss = null;
		
		Optional<String> optional = Optional.of(ss);
		
		System.out.println("oooooooooo " + optional);
		}catch(Exception e) {
			System.out.println("@ND EXCEPTIONNNNNNNN  " + e);
		}
		
		String sss ="hello";
		
		Optional<String> OptionalNull = Optional.ofNullable(sss);
		
		System.out.println("OptionalNull " + OptionalNull);
		
		System.out.println("llll");
		
		System.out.println(OptionalNull.isPresent());

	}

}
