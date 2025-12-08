package Version1.Entity;

import Version1.Repository.UserRepository;
import jakarta.persistence.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@NoArgsConstructor
//@AllArgsConstructor
//@ToString
@Entity
@Table(name = "USERS")
public class User {

    @Id
    @Column(name = "USERID")
    private int userID;
    private String username;
    private String email;
    private String password;
private String role;
    public User() {

    }

    public User(int userID, String username, String email, String password,String role) {
        this.userID = userID;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role=role;
    }



    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setRole(String role) {
        this.username = username;
    }
    public String getRole() {
        return role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}




