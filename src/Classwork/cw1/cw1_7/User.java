package Classwork.cw1.cw1_7;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private int id;
    private String name;
    private String[]skills = new String[500];

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addSkill(int i,String skill){
        if (i >= 0 && i < skills.length){
            skills[i]= skill;
        }
    }
}
