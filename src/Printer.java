public class Printer {
    public volatile boolean isNumber;

    public synchronized void printLetter(int number) {
        if(isNumber){
            try {
               wait();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        System.out.print((char)('A' + number) + " ");
        isNumber = !isNumber;
        notify();
    }

    public synchronized void printNumber(int number) {
        if(!isNumber){
            try {
                wait();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        System.out.print( number + " , ");
        isNumber = !isNumber;
        notify();
    }
}
