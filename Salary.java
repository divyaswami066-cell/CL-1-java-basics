import java.util.Scanner;
class Salary{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter salary:");
        int salary=sc.nextInt();
        System.out.println("enter working days:");
        int work=sc.nextInt();
        System.out.println("enter totall days:");
        int days=sc.nextInt();
        double total=salary/work*days;
        System.out.println("the payable salary is :"+total);
    }
}