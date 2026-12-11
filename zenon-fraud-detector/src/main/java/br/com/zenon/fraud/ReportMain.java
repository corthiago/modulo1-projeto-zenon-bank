package br.com.zenon.fraud;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * reads all lines of csv with stream with no limitation of lines
 * this strategy prevents out of memory error
 * this can be run gracefully even limiting JVM memory to 128MB -> -Xmx128m
 */
public class ReportMain {

    private static final String FILE_NAME = "PS_20174392719_1491204439457_log.csv";

    void main(String[] args) {

        var language = args.length > 0 ? args[0] : "pt";
        var locale = Locale.of(language);

        var integerFormatter = NumberFormat.getIntegerInstance(locale);
        var currencyFormatter = DecimalFormat.getCurrencyInstance(locale);
        currencyFormatter.setCurrency(Currency.getInstance("USD")); // .csv values are in dolar

        var resourceBundle = ResourceBundle.getBundle("report", locale);

        var transactionReport = new TransactionReport();
        var statistics = transactionReport.generate(FILE_NAME);

        var fmtTotalTransactions = integerFormatter.format(statistics.totalTransactions());
        var fmtTotalFrauds = integerFormatter.format(statistics.totalFrauds());
        var fmtTotalAmountFormatted = currencyFormatter.format(statistics.totalAmount());

        var msgTotalTransactions = resourceBundle.getString("total.transactions.quantity");
        var msgTotalFrauds = resourceBundle.getString("total.frauds");
        var msgTotalAmount = resourceBundle.getString("total.amount");

        IO.println("""
                %s: %s
                %s: %s
                %s: %s
                """.formatted(
                        msgTotalTransactions, fmtTotalTransactions,
                        msgTotalFrauds, fmtTotalFrauds,
                        msgTotalAmount, fmtTotalAmountFormatted)
                );
    }

}
