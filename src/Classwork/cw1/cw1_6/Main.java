package Classwork.cw1.cw1_6;

public class Main {
    public static void main(String[] args) {
        String []strings = {"sfd","ddsas","scssd"};
        System.out.println(strings.length);
        System.out.println("******************");
        for (int i = 0; i <strings.length ; i++) {
            String string = strings[i];
            System.out.println(string);
        }
        System.out.println("************");
        for (String string : strings) {
            System.out.println(string);
        }
        System.out.println("************");

        int i = 0;
        while (i < strings.length){
            System.out.println(strings[i]);
            i++;
        }
    }
}
