package h2;

public class H2_main {
	 public static void main(String[] args) {

		 int n = 299;
		 int digits = 0;

		 int[] a = new int[9];

		 // Anzahl der Ziffern bestimmen 
		 if (n == 0) {
		 digits = 1;
		 } else {
		 for (int temp = n; temp > 0; temp /= 10) {
		 digits++;
		 }
		 }

		 // Ziffern ins Array schreiben 
		 int temp = n;
		 for (int index = 8; temp > 0; index--) {
		 a[index] = temp % 10;
		 temp /= 10;
		 }

		 
		 for (int i = 0; i < a.length; i++) {
		 System.out.print(a[i] + " ");
		 }

		 System.out.println("\nZiffernanzahl: " + digits);
		 }
}
