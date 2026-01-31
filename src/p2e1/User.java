package p2e1;

public class User{
    private String name;
    private String email;
    private String role;

    public User(String name, String email, String role){
        this.name=name;
        this.email=email;
        this.role=role;
    }

    public String setName(String name){
        this.name = name;
        return name;
    }

    public String setEmail(String email){
        this.email = email;
        return email;
    }

    public String setRole(String role){
        this.role = role;
        return role;
    }

    @Override
    public String toString(){
        return "Name: " + name + ", email: " + email + ", role: " + role;
    }
}
