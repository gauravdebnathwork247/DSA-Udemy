package LinkedList;
public class LLMain {
	public static void main(String[] args) {
		LinkedList ll = new LinkedList(1);
		ll.append(2);

		System.out.println("Current Head: "+ll.getHead().value);
		System.out.println("Current Tail: "+ll.getTail().value);
		System.out.println("Total Length: "+ll.getLength());
		ll.printAll();
		
		System.err.println("remove last: "+ll.removeLast().value);
		ll.prepend(0);
		ll.prepend(-1);
		ll.prepend(-55);
		ll.append(100);
		System.out.println("Total Length: "+ll.getLength());
		ll.printAll();
		ll.set(1, 17);
		ll.printAll();
		
		
		System.out.println(ll.get(0).value);
		
			}
}
