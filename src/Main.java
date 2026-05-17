public class Main{
    public static void main(String[] args){

        for(int i = 0; i <= 5; i++){
            Multithreading t1 = new Multithreading(i);
            t1.start();
        }
    }
}
