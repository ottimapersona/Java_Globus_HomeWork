package Task_19.example.core;

public class UserProfile {

    public String publicName = "Kate";
    protected String protectedRole = "QA";
    String defaultDepartment = "Testing Department";
    private String privatePassword = "12345";

    public String getPassword() {
        return privatePassword;
    }

    public void setPassword(String newPassword) {
        this.privatePassword = newPassword;
    }

}