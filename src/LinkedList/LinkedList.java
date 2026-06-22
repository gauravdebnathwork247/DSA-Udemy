package LinkedList;

public class LinkedList {
	private Node head;
	private Node tail;
	private int length;

	class Node {
		int value;
		Node next;
		

		Node(int value) {
			this.value = value;
		}
	}

	public LinkedList(int value) {
		Node newNode = new Node(value);
		head = newNode;
		tail = newNode;
		length = 1;
	}

	public Node getHead() {
		return head;
	}

	public Node getTail() {
		return tail;
	}

	public int getLength() {
		return length;
	}

	public void printAll() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.value + "->");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public void append(int value) {

		if (head == null)
			return;
		Node newNode = new Node(value);
		tail.next = newNode;
		tail = newNode;
		length++;
	}

	public Node removeLast() {
		if (length == 0)
			return null;
		Node prev = head;
		Node temp = head;
		while (temp.next != null) {
			prev = temp;
			temp = temp.next;
		}
		tail = prev;
		tail.next = null;
		length--;
		if (length == 0) {
			head = null;
			tail = null;
		}
		return temp;
	}

	public void prepend(int value) {
		Node newNode = new Node(value);
		if (length == 0) {
			head = newNode;
			tail = newNode;
		} else {
			newNode.next = head;
			head = newNode;
		}
		length++;
	}

	public Node get(int index) {
		if (index < 0 && index >= length)
			return null;
		Node temp = head;
		for (int i = 0; i < index; i++)
			temp = temp.next;

		return temp;
	}
	
//	public Node set(int index, int num) {
//		if (index < 0 && index >= length)
//			return null;
//		Node temp = head;
//		Node prev = head;
//		for (int i = 0; i < index; i++)
//		{	prev=temp;
//			temp = temp.next;
//		}
//        prev.value=num;
//		return temp;
//	}
	
	public boolean set(int index, int value) {
		Node temp = get(index);
		if(temp != null) {
			temp.value=value;
			return true;
		}
		return false;
	}
}