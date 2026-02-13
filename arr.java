/*class arr{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println(arr[2]+arr[4]);
    }
}*/


import java.util.Scanner;
class arr{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] name = new String[5];

        name[0]=sc.nextLine();
        name[1]=sc.nextLine();
        name[3]=sc.nextLine();

        System.out.println(name[0]+name[3]);
        System.out.println(name[2]);
    }
}