public class Donation {
    private double amount;
    private Donor donor;
    private Charity charity;

    public Donation(double amount, Donor donor, Charity charity) {
        this.amount = amount;
        this.donor = donor;
        this.charity = charity;
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Donor getDonor() { return donor; }
    public void setDonor(Donor donor) { this.donor = donor; }

    public Charity getCharity() { return charity; }
    public void setCharity(Charity charity) { this.charity = charity; }

    public void printInfo() {
        System.out.println(donor.getName() + " donated $" + amount + " to " + charity.getName());
    }
}
