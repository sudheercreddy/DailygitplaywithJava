
public class StringEg {
	public static void main(String[] args) {

		String rawText = "Membership #: 1101000309218945";
		
		
		String num = rawText.replaceAll("Membership #:", "").trim();
		System.out.println(num);
		
	}

}
