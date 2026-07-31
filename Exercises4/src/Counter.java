public class Counter {

    private int count;

    public void click(){
        count++;
    }

    public int getCount(){
        return count;
    }

    public void reset(){
        count = 0;
    }

    public static void main(String[]args){

        Counter c1 = new Counter();
        Counter c2 = new Counter();

        System.out.println(c1.getCount());
        System.out.println(c2.getCount());

        c1.click();
        c1.click();
        c2.click();

        System.out.println("c1 after clicks: " + c1.getCount());
        System.out.println("c2 after clicks: " + c2.getCount());

        c1.reset();
        System.out.println("c1 after reset: " + c1.getCount());
    }
}


