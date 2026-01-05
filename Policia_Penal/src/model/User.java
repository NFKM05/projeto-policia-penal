package model;

public class User {

    private String user = "";
    private String password = "";
    private String cpf = "";
    private String email = "";

    public User(String user, String password, String cpf, String email){
        this.user = user;
        this.password = password;
        this.cpf = cpf;
        this.email = email;
    }

    public String getUser(){
        return user;
    }

    public void setUser(String user){
        this.user = user;
    }


    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }


    public String getCpf(){
        return cpf;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }


    public String getEmail(){
        return email;
    }


    public void setEmail(String email){
        this.email = email;
    }
}
