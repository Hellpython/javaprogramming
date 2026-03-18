package garbage;

public class GarbageEx {

	public static void main(String[] args) {
		
		String a = new String("Good");
		String b = new String("Bad");
		String c = new String("Normal");
		
		String d, e;
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println();
		
		System.out.println("a -> " +Integer.toHexString(System.identityHashCode(a)));
		System.out.println("b -> " +Integer.toHexString(System.identityHashCode(b)));
		System.out.println("c -> " +Integer.toHexString(System.identityHashCode(c)));
		
		d = c;
		
		System.out.println("d -> " +Integer.toHexString(System.identityHashCode(d)));
		
		a = null;
		System.out.println("a -> " +Integer.toHexString(System.identityHashCode(a)));

		c = null;
		System.out.println("c -> " +Integer.toHexString(System.identityHashCode(c)));
		System.out.println("d -> " +Integer.toHexString(System.identityHashCode(d)));

//		System.out.println(d);
//		System.out.println(e);


		
		
	}

}
