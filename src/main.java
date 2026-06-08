void main() {
    // Declaring Variables
  double ccBalance = 5000.0;
  final double INTEREST_RATE = .17;
  double interestDue = 0;

  // Processing and Output
  interestDue = ccBalance * INTEREST_RATE;
  System.out.println("Interest Due after 1 month of non-payment: " + interestDue);

  interestDue = interestDue + (ccBalance * INTEREST_RATE);
  System.out.println("Interest Due after 2 months of non-payment: " + interestDue);
}