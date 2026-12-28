package com.example.entities;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.example.enums.Role;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private Role role;
//    public User(){}
//    public User(String name,String surname,String email,Role role){
//        this.name=name;
//        this.surname=surname;
//        this.email=email;
//        this.role=role;
//    }
//    public Long getId(){
//        return id;
//    }
//    public void  setId(Long id){
//        this.id=id;
//    }
//public String getName(){
//        return name;
//}
//public void setName(String name ){
//        this.name=name;
//}
//    public String getSurname(){
//        return surname;
//    }
//    public void setSurname(String surname){
//        this.surname=surname;
//    }
//    public String getEmail(){
//        return email;
//    }
//    public void setEmail(String email){
//        this.email=email;
//    }
//    public Role getRole(){
//        return role;
//    }
//    public void setRole(Role role){
//        this.role=role;
//    }

}
