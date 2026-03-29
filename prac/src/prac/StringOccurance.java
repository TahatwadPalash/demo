package prac;

import java.util.HashMap;
import java.util.Optional;
import java.util.Set;

public class StringOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Whichh service delivery model attribute of cloud computing must be incorporated in a public cloud implementatio ";

		String str1[] = str.split(" ");

		HashMap<String, String> map = new HashMap();

		for (String str2 : str1) {

			map.put(str2, str2);

			
			String gett = map.get(str2);

			Set<String> keySet = map.keySet();

			System.out.println("Keyyyyyyyy " + keySet);
			System.out.println("optionof ");

			System.out.println("gettt " + gett);

			Optional<String> optionNullable = Optional.ofNullable(gett);

			// Optional <String> optionof = Optional.of(gett);

			System.out.println("optionNullable " + optionNullable);

			// System.out.println("optionof " + optionof);

			System.out.println("occurence " + gett.length());

			/*
			 * System.out.println("ttttttt" + gett); System.out.println("map get " +
			 * map.get(str2));
			 */
		}

		/*
		 * for(int i=0;i<str1.length;i++) {
		 * 
		 * System.out.println(str1[i]); map.put(str1[i], str1[i]);
		 * //System.out.println("length " + str1.length); }
		 * 
		 * 
		 * 
		 * System.out.println("HashMap " + map);
		 * 
		 */
	}

}
