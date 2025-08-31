import java.util.Scanner;

public class PseudoLinkedList {
    private int[] elements;
    private int size;

    public PseudoLinkedList() {
        elements = new int[5];
        size = 0;
    }

    public void add(int value) {
        if (size == elements.length) {
            int[] newArr = new int[elements.length * 2];
            for (int i = 0; i < elements.length; i++) {
                newArr[i] = elements[i];
            }
            elements = newArr;
        }
        elements[size] = value;
        size++;
    }

    public int poll() {
        if (size == 0) {
            return -1;
        }
        int first = elements[0];
        for (int i = 1; i < size; i++) {
            elements[i - 1] = elements[i];
        }
        size--;
        return first;
    }

    public int peek() {
        if (size == 0) {
            return -1;
        }
        return elements[0];
    }

    public int pop() {
        if (size == 0) {
            return -1;
        }
        int last = elements[size - 1];
        size--;
        return last;
    }

    public void printElements() {
        if (size == 0) {
            System.out.println("List is empty.");
        } else {
            System.out.print("Elements: ");
            for (int i = 0; i < size; i++) {
                System.out.print(elements[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PseudoLinkedList list = new PseudoLinkedList();

        while (true) {
            System.out.println("\n--- Pseudo Linked List Menu ---");
            System.out.println("1. Add element");
            System.out.println("2. Poll (remove first)");
            System.out.println("3. Peek (view first)");
            System.out.println("4. Pop (remove last)");
            System.out.println("5. Display elements");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to add: ");
                    int val = sc.nextInt();
                    list.add(val);
                    System.out.println(val + " added.");
                    break;
                case 2:
                    int polled = list.poll();
                    if (polled == -1) {
                        System.out.println("List is empty. Nothing to poll.");
                    } else {
                        System.out.println("Polled: " + polled);
                    }
                    break;
                case 3:
                    int peeked = list.peek();
                    if (peeked == -1) {
                        System.out.println("List is empty. Nothing to peek.");
                    } else {
                        System.out.println("Peek: " + peeked);
                    }
                    break;
                case 4:
                    int popped = list.pop();
                    if (popped == -1) {
                        System.out.println("List is empty. Nothing to pop.");
                    } else {
                        System.out.println("Popped: " + popped);
                    }
                    break;
                case 5:
                    list.printElements();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
