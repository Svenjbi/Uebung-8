package h1;

public class Bruch {
	private int zaehler;
	private int nenner;

	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}

	private int ggT(int x, int y) {

		while (y != 0) {
			int r = x % y;
			x = y;
			y = r;
		}
		return x;
	}

	public void kuerzen() {

		int teiler = ggT(this.zaehler, this.nenner);

		this.zaehler = this.zaehler / teiler;
		this.nenner = this.nenner / teiler;
	}

	public boolean hatGleichenWert(Bruch b) {

		return (this.zaehler * b.nenner) == (this.nenner * b.zaehler);
	}

	public String toString() {
		return zaehler + "/" + nenner;

	}
}
