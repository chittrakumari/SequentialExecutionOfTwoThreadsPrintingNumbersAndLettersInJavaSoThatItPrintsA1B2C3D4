public class TaskLetterNumberRunnable implements Runnable{
    public int maxNumber;
    public Printer printer;
    public boolean letter;

    public TaskLetterNumberRunnable(int maxNumber,Printer printer,boolean letter){
       this.maxNumber = maxNumber;
        this.printer = printer;
        this.letter = letter;
    }
    @Override
    public void run(){
        int number = 0;

        while (number<maxNumber){
            if(letter) {
                printer.printLetter(number);

            }
            else {
                printer.printNumber(number);
            }
            number = number+1;

        }



    }
}
