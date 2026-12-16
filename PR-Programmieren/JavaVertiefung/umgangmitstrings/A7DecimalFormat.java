package umgangmitstrings;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class A7DecimalFormat {
	public static void main(String[] args) {
		double d = 12345.67890;

		DecimalFormat dfOriginal = new DecimalFormat("###,##0.00");
		System.out.println("Original: " + dfOriginal.format(d));

		DecimalFormatSymbols chSymbols = new DecimalFormatSymbols(Locale.GERMAN);
		chSymbols.setGroupingSeparator('\'');
		chSymbols.setDecimalSeparator('.');

		DecimalFormat df1 = new DecimalFormat("#", chSymbols);
		DecimalFormat df2 = new DecimalFormat("#.#", chSymbols);
		DecimalFormat df3 = new DecimalFormat("#,###.###", chSymbols);
		DecimalFormat df4 = new DecimalFormat("#,##0.00000", chSymbols);

		System.out.println("12346:       " + df1.format(d));
		System.out.println("12345.7:     " + df2.format(d));
		System.out.println("12'345.679:  " + df3.format(d));
		System.out.println("12'345.67890:" + df4.format(d));
	}
}
