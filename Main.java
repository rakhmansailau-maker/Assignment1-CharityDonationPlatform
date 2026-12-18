public class Main {
    public static void main(String[] args) {
        Donor d1 = new Donor("Alihan", "alihan@mail.com");
        Donor d2 = new Donor("Arman", "arman@mail.com");

        Charity c1 = new Charity("Green Earth", 5000);
        Charity c2 = new Charity("Help Kids", 10000);

        Donation don1 = new Donation(100, d1, c1);
        Donation don2 = new Donation(250, d2, c2);

        d1.printInfo();
        c1.printInfo();
        don1.printInfo();
        don2.printInfo();

        don1.setAmount(300);
        System.out.println("Updated donation 1: $" + don1.getAmount());

        if (don1.getAmount() > don2.getAmount()) {
            System.out.println("Donation 1 is bigger");
        } else if (don1.getAmount() < don2.getAmount()) {
            System.out.println("Donation 2 is bigger");
        } else {
            System.out.println("Donations are equal");
        }
    }
}