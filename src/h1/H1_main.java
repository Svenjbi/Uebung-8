package h1;

public class H1_main {

	public static void main(String[] args) {
		Bruch meinBruch = new Bruch(12, 36);

		System.out.println("Bruch vor dem Kürzen: " + meinBruch.toString());

		meinBruch.kuerzen();

		System.out.println("Bruch nach dem Kürzen: " + meinBruch.toString());

		Bruch b1 = new Bruch(1, 3);
		Bruch b2 = new Bruch(2, 6);

		if (b1.hatGleichenWert(b2)) {
			System.out.println("1/3 und 2/6 sind gleichwertig.");
		} else {
			System.out.println("Sie sind nicht gleichwertig.");
		}

	}

}
