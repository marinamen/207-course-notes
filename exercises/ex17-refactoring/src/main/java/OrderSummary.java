import java.util.Locale;

/**
 * Exercise (Chapter 13: Refactoring Techniques) — cleaning up a long method.
 *
 * <p>Refactored with Extract Method, Split Loop, Slide Statements, and named
 * constants. {@code OrderSummaryTest} still passes.
 *
 * <p>Relevant reading: 13.2 Extract Method, 13.5 Split Loop, 13.6 Slide
 * Statements.
 */
public class OrderSummary {

  /** Orders with a subtotal above this amount get a discount. */
  private static final double DISCOUNT_THRESHOLD = 200.0;

  /** The discount rate applied to orders above the threshold (10%). */
  private static final double DISCOUNT_RATE = 0.10;

  /** The sales tax rate (13%). */
  private static final double TAX_RATE = 0.13;

  /** An item at or above this price counts as a premium item. */
  private static final double PREMIUM_PRICE = 100.0;

  /**
   * Builds a human-readable, multi-line summary of an order.
   *
   * <p>An order gets a 10% discount when its subtotal is more than $200, and tax
   * is then charged on the discounted amount. An item costing $100 or more counts
   * as a "premium" item.
   *
   * @param customer the customer's name
   * @param itemNames the name of each item, in order
   * @param itemPrices the price of each item, in the same order as {@code itemNames}
   * @return the formatted summary, with lines separated by {@code \n}
   */
  public static String summarize(String customer, String[] itemNames, double[] itemPrices) {
    double subtotal = subtotal(itemPrices);
    int premiumCount = countPremium(itemPrices);
    double discount = discount(subtotal);
    double taxable = subtotal - discount;
    double tax = taxable * TAX_RATE;
    double total = taxable + tax;
    return buildReport(
        customer, itemNames, itemPrices, premiumCount, subtotal, discount, tax, total);
  }

  private static double subtotal(double[] itemPrices) {
    double subtotal = 0.0;
    for (double price : itemPrices) {
      subtotal += price;
    }
    return subtotal;
  }

  private static int countPremium(double[] itemPrices) {
    int premiumCount = 0;
    for (double price : itemPrices) {
      if (price >= PREMIUM_PRICE) {
        premiumCount++;
      }
    }
    return premiumCount;
  }

  private static double discount(double subtotal) {
    if (subtotal > DISCOUNT_THRESHOLD) {
      return subtotal * DISCOUNT_RATE;
    }
    return 0.0;
  }

  private static String buildReport(
      String customer,
      String[] itemNames,
      double[] itemPrices,
      int premiumCount,
      double subtotal,
      double discount,
      double tax,
      double total) {
    StringBuilder report = new StringBuilder();
    report.append("Order summary for ").append(customer).append("\n");
    report.append("----------------------\n");
    for (int i = 0; i < itemNames.length; i++) {
      report.append(formatItem(itemNames[i], itemPrices[i]));
    }
    report.append(String.format(Locale.US, "Items: %d\n", itemNames.length));
    report.append(String.format(Locale.US, "Premium items: %d\n", premiumCount));
    report.append(String.format(Locale.US, "Subtotal: $%.2f\n", subtotal));
    report.append(String.format(Locale.US, "Discount: $%.2f\n", discount));
    report.append(String.format(Locale.US, "Tax: $%.2f\n", tax));
    report.append(String.format(Locale.US, "Total: $%.2f", total));
    return report.toString();
  }

  private static String formatItem(String name, double price) {
    return String.format(Locale.US, "%s: $%.2f\n", name, price);
  }
}
