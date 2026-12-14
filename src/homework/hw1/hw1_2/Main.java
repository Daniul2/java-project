package homework.hw1.hw1_2;

public class Main {
    public static void main(String[] args) {
        Comment[] comments = {
                new Comment(1, 1, "Nice post", "anna@example.com", "Really liked it"),
                new Comment(1, 2, "Question", "oleh@example.com", "Can you explain more?"),
                new Comment(2, 3, "Thanks", "iryna@example.com", "Very helpful"),
                new Comment(2, 4, "Disagree", "taras@example.com", "I think otherwise"),
                new Comment(3, 5, "Great", "maria@example.com", "Keep going!")
        };

        for (Comment comment : comments) {
            System.out.println(comment);
        }
    }
}
