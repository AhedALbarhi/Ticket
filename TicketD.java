import java.util.Scanner;

public class TicketD {
    public static void main(String[] args) {

        //Declaration
        Scanner inputSr = new Scanner(System.in);

        //100 variable to store customers feedbacks
        String[] Customerfeedback = new String[5];

        Customerfeedback[0]= "This is the 1st feedback";
        Customerfeedback[1]= "This is the 2nd feedback";
        Customerfeedback[2]= "This is the 3rd feedback";
        Customerfeedback[3]= "This is the 4th feedback";
        Customerfeedback[4]= "This is the 5th feedback";

        System.out.println(Customerfeedback[0]);
        System.out.println(Customerfeedback[1]);
        System.out.println(Customerfeedback[2]);
        System.out.println(Customerfeedback[3]);
        System.out.println(Customerfeedback[4]);

        Customerfeedback[2] = "This is the MODIFIED feedback";
        System.out.print(Customerfeedback[2]);

        //this program without loops
    }
}
