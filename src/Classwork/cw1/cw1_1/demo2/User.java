package Classwork.cw1.cw1_1.demo2;

import lombok.*;

@Data               // getters, setters, toString, equals, hashCode
@NoArgsConstructor  // new User()
@AllArgsConstructor // new User(id, name, status, weight)
@Getter
@Setter
@ToString(exclude = {"id"})
public class User {
  private int id;
  private String name;
  private boolean status;
  private double weight;

  public String greeting(String msg) {
    return msg + " my name is - " + this.name;
  }
}
