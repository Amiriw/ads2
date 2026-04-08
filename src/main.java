public class main {

    static class BankAccount {
        String number;
        String name;
        double balance;

        BankAccount(String number, String name, double balance) {
            this.number = number;
            this.name = name;
            this.balance = balance;
        }

        public String toString() {
            return number + " | " + name + " | Balance: " + (long) balance;
        }
    }

    static class AccountLinkedList {

        static class Node {
            BankAccount data;
            Node next;

            Node(BankAccount data) {
                this.data = data;
            }
        }

        Node head;

        void add(BankAccount account) {
            Node newNode = new Node(account);

            if (head == null) {
                head = newNode;
                return;
            }

            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        BankAccount findByName(String name) {
            Node current = head;

            while (current != null) {
                if (current.data.name.equalsIgnoreCase(name)) {
                    return current.data;
                }
                current = current.next;
            }

            return null;
        }

        void printAll() {
            Node current = head;
            int index = 1;

            while (current != null) {
                System.out.println(index + ". " + current.data);
                index++;
                current = current.next;
            }
        }
    }

    static class StringStack {
        private String[] arr;
        private int capacity;
        private int top;

        StringStack(int cap) {
            capacity = cap;
            arr = new String[capacity];
            top = -1;
        }

        void push(String value) {
            if (top == capacity - 1) {
                System.out.println("Stack Overflow");
                return;
            }

            arr[++top] = value;
        }

        String pop() {
            if (top == -1) {
                return null;
            }

            String value = arr[top];
            arr[top] = null;
            top--;
            return value;
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    static class StringQueue {
        private String[] arr;
        private int capacity;
        private int front;
        private int rear;
        private int size;

        StringQueue(int cap) {
            capacity = cap;
            arr = new String[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        void offer(String value) {
            if (size == capacity) {
                System.out.println("Queue Overflow");
                return;
            }

            rear = (rear + 1) % capacity;
            arr[rear] = value;
            size++;
        }

        String poll() {
            if (size == 0) {
                return null;
            }

            String value = arr[front];
            arr[front] = null;
            front = (front + 1) % capacity;
            size--;
            return value;
        }

        boolean isEmpty() {
            return size == 0;
        }

        public String toString() {
            String result = "[";

            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                result += arr[index];
                if (i < size - 1) {
                    result += ", ";
                }
            }

            result += "]";
            return result;
        }
    }

    static AccountLinkedList accounts = new AccountLinkedList();
    static StringStack history = new StringStack(100);
    static StringQueue bills = new StringQueue(100);
    static StringQueue requests = new StringQueue(100);
    static BankAccount[] arr = new BankAccount[3];
    static int idCounter = 100;

    static String input() {
        StringBuilder text = new StringBuilder();

        try {
            while (true) {
                int ch = System.in.read();

                if (ch == -1 || ch == '\n') {
                    break;
                }

                if (ch != '\r') {
                    text.append((char) ch);
                }
            }
        } catch (Exception e) {
            return "";
        }

        return text.toString().trim();
    }

    static double amount() {
        try {
            return Double.parseDouble(input());
        } catch (Exception e) {
            return 0;
        }
    }

    static String newId() {
        idCounter++;
        return "ACC" + idCounter;
    }

    static BankAccount find(String name) {
        return accounts.findByName(name);
    }

    static void addAccount(String name) {
        BankAccount account = new BankAccount(newId(), name, 0);
        accounts.add(account);
        System.out.println("Account created for: " + name);
    }

    static void deposit(String name, double amt) {
        BankAccount account = find(name);

        if (account == null) {
            System.out.println("Not found.");
            return;
        }

        account.balance = account.balance + amt;

        String transaction = "Deposit " + (long) amt + " to " + name;
        history.push(transaction);

        System.out.println(transaction + " | New balance: " + (long) account.balance);
    }

    static void withdraw(String name, double amt) {
        BankAccount account = find(name);

        if (account == null) {
            System.out.println("Not found.");
            return;
        }

        if (account.balance < amt) {
            System.out.println("Insufficient funds.");
            return;
        }

        account.balance = account.balance - amt;

        String transaction = "Withdraw " + (long) amt + " from " + name;
        history.push(transaction);

        System.out.println(transaction + " | New balance: " + (long) account.balance);
    }

    public static void main(String[] args) {
        arr[0] = new BankAccount("ACC001", "Ali", 150000);
        arr[1] = new BankAccount("ACC002", "Sara", 220000);
        arr[2] = new BankAccount("ACC003", "Timur", 80000);

        for (int i = 0; i < arr.length; i++) {
            accounts.add(arr[i]);
        }

        while (true) {
            System.out.println("\n1-Bank  2-ATM  3-Admin  4-Exit");

            switch (input()) {
                case "1":
                    bankMenu();
                    break;
                case "2":
                    atmMenu();
                    break;
                case "3":
                    adminMenu();
                    break;
                case "4":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid.");
            }
        }
    }

    static void bankMenu() {
        while (true) {
            System.out.println("\n-- BANK -- 1-Request account  2-Deposit  3-Withdraw  4-All accounts  5-Search  6-Add bill  7-Undo  0-Back");

            switch (input()) {
                case "1":
                    System.out.print("Name: ");
                    requests.offer(input());
                    System.out.println("Request submitted.");
                    break;
                case "2":
                    System.out.print("Name: ");
                    String depositName = input();
                    System.out.print("Amount: ");
                    deposit(depositName, amount());
                    break;
                case "3":
                    System.out.print("Name: ");
                    String withdrawName = input();
                    System.out.print("Amount: ");
                    withdraw(withdrawName, amount());
                    break;
                case "4":
                    accounts.printAll();
                    break;
                case "5":
                    System.out.print("Name: ");
                    BankAccount found = find(input());
                    if (found == null) {
                        System.out.println("Not found.");
                    } else {
                        System.out.println(found);
                    }
                    break;
                case "6":
                    System.out.print("Bill name: ");
                    bills.offer(input());
                    System.out.println("Bill added.");
                    break;
                case "7":
                    if (history.isEmpty()) {
                        System.out.println("Nothing to undo.");
                    } else {
                        System.out.println("Undo: " + history.pop());
                    }
                    break;
                case "0":
                    return;
            }
        }
    }

    static void atmMenu() {
        System.out.print("Username: ");
        BankAccount account = find(input());

        if (account == null) {
            System.out.println("Not found.");
            return;
        }

        while (true) {
            System.out.println("\n-- ATM [" + account.name + "] -- 1-Balance  2-Withdraw  0-Back");

            switch (input()) {
                case "1":
                    System.out.println("Balance: " + (long) account.balance);
                    break;
                case "2":
                    System.out.print("Amount: ");
                    withdraw(account.name, amount());
                    break;
                case "0":
                    return;
            }
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\n-- ADMIN -- 1-Pending requests  2-Process request  3-Bill queue  4-Process bill  5-All accounts  6-Array  0-Back");

            switch (input()) {
                case "1":
                    if (requests.isEmpty()) {
                        System.out.println("None.");
                    } else {
                        System.out.println("Pending: " + requests);
                    }
                    break;
                case "2":
                    if (requests.isEmpty()) {
                        System.out.println("No requests.");
                    } else {
                        addAccount(requests.poll());
                    }
                    break;
                case "3":
                    if (bills.isEmpty()) {
                        System.out.println("Empty.");
                    } else {
                        System.out.println("Bills: " + bills);
                    }
                    break;
                case "4":
                    if (bills.isEmpty()) {
                        System.out.println("No bills.");
                    } else {
                        System.out.println("Processed: " + bills.poll());
                    }
                    break;
                case "5":
                    accounts.printAll();
                    break;
                case "6":
                    System.out.println("Physical Array:");
                    for (int i = 0; i < arr.length; i++) {
                        System.out.println("[" + i + "] " + arr[i]);
                    }
                    break;
                case "0":
                    return;
            }
        }
    }
}
