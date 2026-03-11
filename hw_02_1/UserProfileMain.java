package hw_02_1;

public class UserProfileMain {
    public static void main(String[] args) {

        UserProfile user1 = new UserProfile(1, "Aleksey", "alek@mail.com", 25);
        UserProfile user2 = new UserProfile(2, "Lena", "lena@mail.com", 20);

        System.out.println(user1.getUsername());
        System.out.println(user1.getEmail());
        System.out.println(user1.getAge());
        System.out.println(user1.isVerified());

        user1.verify();
        System.out.println(user1.isVerified());

        System.out.println(user2.getUsername());
        System.out.println(user2.getEmail());
        System.out.println(user2.getAge());
        System.out.println(user2.isVerified());


        try {
            UserProfile bad = new UserProfile(3, "Fe", "bad.com", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }



    }

}
