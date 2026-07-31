public class Email {

    public static void main(String[] args) {



        for (int index = 0; index < 5; index++) {
            sendEmail(); //Necesito hacer el metodo estatico para poder invocarlo
        }

        //....

    }

    //Function
    public static void sendEmail() {
        System.out.println("Email sent");
    }

    public static void sendEmailToUser(String email) {
        System.out.println("Email sent to " + email);

    }

}