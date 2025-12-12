package h2;

public class H2_main {
	public static void main(String[] args) {

		SimpleList myList = new SimpleList();

		myList.append(2);
		myList.append(4);
		myList.append(8);
		myList.append(10);
		myList.append(12);
		myList.append(11);
		myList.append(40);

		System.out.println("Liste nach dem Befüllen:");
		myList.printList();

		System.out.println("\nLösche 11");
		myList.deleteVal(11);
		myList.printList();

		System.out.println("\nLösche 2 ");
		myList.deleteVal(2);
		myList.printList();

	}
}
