public class AccountTest {
    public static void main(String[] args) {
        // Membuat rekening dengan constructor
        SavingsAccount sa1 = new SavingsAccount("Damien", 1000, 0.02);
        SavingsAccount sa2 = new SavingsAccount("Bill", 2000, 0.03);

        // Menampilkan data rekening
        sa1.displayCustomer();
        sa2.displayCustomer();
    }
}