public class Main {
    public static void main(String[] args) {
        User john = new User("John", 1954, 2, 18);
        john.displayInfo();

        System.out.println("--------------------");

        Admin nicolas = new Admin("Nicolas", 1964, 1, 9);

        System.out.println("Testing displayInfo(true):");
        nicolas.displayInfo(true);

        System.out.println("\nTesting displayInfo(false):");
        nicolas.displayInfo(false);
        nicolas.displayHappyBirthday();


    }
}