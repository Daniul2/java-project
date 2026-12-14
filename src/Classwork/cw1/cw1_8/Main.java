package Classwork.cw1.cw1_8;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
//        User[] users = new User[2];
//        users[0] = new User(1, "Vasya");
//        users[1] = new User(2, "Petya");
//        System.out.println(users);
//        System.out.println(Arrays.toString(users));
//        ArrayList<User> users = new ArrayList();
//        users.add(new User(1, "hhshhs"));
//        users.add(new User(2, "hddsasss"));
//        System.out.println(users);
//        System.out.println(users.get(0));
//        System.out.println(users.size());
        User vasya = new User(1,"Vasya");
        ArrayList<String> skills = vasya.getSkills();
        skills.add("java");
        skills.add("java 2");
        skills.add("java 5");
        skills.add("java 9");
        skills.add("java 17");
        System.out.println(vasya);
        skills.remove(0);
        System.out.println(vasya);
    }
}
