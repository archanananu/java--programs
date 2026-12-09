import java.util.Scanner;
class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int seatperRow = sc.nextInt();
        int seatNumber = sc.nextInt();
        int total = 9*seatperRow;
        if(seatNumber > total){
            System.out.println("Invalid seat number");
        
        }
        else if (seatNumber % seatperRow ==0 || seatNumber%seatperRow==1){
            System.out.println("Window seat");
        
        }
        else{
            System.out.println("not a Window seat");
        }
    }
}
