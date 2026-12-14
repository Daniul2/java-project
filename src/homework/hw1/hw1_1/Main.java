package homework.hw1.hw1_1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post(1, 1, "First post", "Body of the first post"));
        posts.add(new Post(1, 2, "Second post", "Body of the second post"));
        posts.add(new Post(2, 3, "Third post", "Body of the third post"));
        posts.add(new Post(2, 4, "Fourth post", "Body of the fourth post"));
        posts.add(new Post(3, 5, "Fifth post", "Body of the fifth post"));

        for (Post post : posts) {
            System.out.println(post);
        }
    }
}
