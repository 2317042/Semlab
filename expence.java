// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.ArrayList;
import java.util.Iterator;

public class expence {
   public expence() {
   }

   public static void main(String[] var0) {
      System.out.println("=== Expense Tracker ===");
      ArrayList var1 = new ArrayList();
      var1.add(new Expense("Groceries", 50.25, "2025-09-11"));
      var1.add(new Expense("Utilities", 75.5, "2025-09-10"));
      var1.add(new Expense("Transport", 20.0, "2025-09-11"));
      var1.add(new Expense("Entertainment", 40.0, "2025-09-09"));
      System.out.printf("%-15s %-10s %-12s%n", "Item", "Amount", "Date");
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         Expense var3 = (Expense)var2.next();
         System.out.printf("%-15s $%-9.2f %-12s%n", var3.item, var3.amount, var3.date);
      }

      double var6 = 0.0;

      Expense var5;
      for(Iterator var4 = var1.iterator(); var4.hasNext(); var6 += var5.amount) {
         var5 = (Expense)var4.next();
      }

      System.out.printf("Total Expenses: $%.2f%n", var6);
      System.out.println("=== End of Expense Tracker ===");
   }
}
