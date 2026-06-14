/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBUtls;

/**
 *
 * @author lmqua
 */
public class Users {
    private String userName;
    private String password;
    private String lastname;
    private boolean isAmin;

    public Users() {

    }

    public Users(String userName, String password, String lastname, boolean isAmin) {
        this.userName = userName;
        this.password = password;
        this.lastname = lastname;
        this.isAmin = isAmin;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public boolean isIsAmin() {
        return isAmin;
    }

    public void setIsAmin(boolean isAmin) {
        this.isAmin = isAmin;
    }

    @Override
    public String toString() {
        return "Users{" + "userName=" + userName + ", password=" + password + ", lastname=" + lastname + ", isAmin=" + isAmin + '}';
    }
    
    
        
    
}
