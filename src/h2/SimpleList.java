package h2;

public class SimpleList {
	private Node head;

	public SimpleList() {
		this.head = null;
	}

	public Node getHead() {
		return this.head;
	}

	public Node getLast() {
		if (this.head == null) {
			return null;
		}
		Node current = this.head;
		while (current.next != null) {
			current = current.next;
		}
		return current;
	}

	public void append(int value) {
		Node newNode = new Node(value);

		if (this.head == null) {

			this.head = newNode;
		} else {

			Node last = getLast();
			last.next = newNode;
		}
	}

	public boolean contains(int value) {
		Node current = this.head;
		while (current != null) {
			if (current.value == value) {
				return true;
			}
			current = current.next;
		}
		return false;
	}

	public int searchVal(int value) {
		if (contains(value)) {
			return value;
		} else {
			return -1;
		}
	}

	public boolean deleteVal(int value) {
		if (this.head == null) {
			return false;
		}

		if (this.head.value == value) {
			this.head = this.head.next;
			return true;
		}

		Node current = this.head;
		while (current.next != null) {
			if (current.next.value == value) {

				current.next = current.next.next;
				return true;
			}
			current = current.next;
		}

		return false;
	}

	public void printList() {
		Node current = head;
		while (current != null) {
			System.out.print(current.value + (current.next != null ? ", " : ""));
			current = current.next;
		}
		System.out.println();
	}

}
