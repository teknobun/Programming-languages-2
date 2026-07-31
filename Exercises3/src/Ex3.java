import java.util.Random;
public class Ex3 {

    public static void main(String[]args){
        Random random = new Random();


        String phoneNum = "";
        int digit1 = random.nextInt(0,8);
        int digit2 = random.nextInt(0,8);
        int digit3 = random.nextInt(0,8);
        int middleNum = random.nextInt(100,656);
        int digit4 = random.nextInt(10);
        int digit5 = random.nextInt(10);
        int digit6 = random.nextInt(10);
        int digit7 = random.nextInt(10);

        phoneNum = phoneNum + digit1;
        phoneNum = phoneNum + digit2;
        phoneNum = phoneNum + digit3;
        phoneNum = phoneNum + "-";
        phoneNum = phoneNum + middleNum;
        phoneNum = phoneNum + "-";
        phoneNum = phoneNum + digit4;
        phoneNum = phoneNum + digit5;
        phoneNum = phoneNum + digit6;
        phoneNum = phoneNum + digit7;

        System.out.println(phoneNum);
    }
}
