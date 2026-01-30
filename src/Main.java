public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Printer printer = new Printer();
        Thread t1 = new Thread(new TaskLetterNumberRunnable(26,printer,true));
        Thread t2 = new Thread(new TaskLetterNumberRunnable(26,printer,false));
        t1.start();
        t2.start();
    }
}