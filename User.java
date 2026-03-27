import java.time.*;
abstract class User {
    private String userId;
    private String name;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;

    public User(String userId,String name,String email,String password,Role role){
        this.userId=userId;
        this.name=name;
        this.email=email;
        this.password=password;
        this.role=role;
        this.createdAt=LocalDateTime.now();
    }

    public String getUserId(){
        return userId;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public Role getRole(){
        return role;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public boolean checkPassword(String password){
        return this.password.equals(password);
    }
    

    
}