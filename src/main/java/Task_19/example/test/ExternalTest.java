
package Task_19.example.test;

import Task_19.example.core.UserProfile;

public class ExternalTest {
    public static void main(String[] args) {
        UserProfile user = new UserProfile();

        System.out.println("Public имя: " + user.publicName);

        System.out.println("Пароль через геттер: " + user.getPassword());

        ChildProfile child = new ChildProfile();
        child.showProtectedField(); // Работает, потому что ChildProfile наследует UserProfile
    }
}

class ChildProfile extends UserProfile {
    public void showProtectedField() {
        System.out.println("Protected роль из наследника: " + this.protectedRole);
    }
}