package practice10;

interface PrintableDocument {
    String formatForPrinter();
}
final class FiscalReceipt implements PrintableDocument {
    private final String fiscalNumber;
    private final double totalAmount;
    private final double vatAmount;
    public FiscalReceipt(String fiscalNumber, double totalAmount) {
        this.fiscalNumber = fiscalNumber;
        this.totalAmount = totalAmount;
        this.vatAmount = totalAmount * 0.20;
    }
    @Override
    public String formatForPrinter() {
        return "=== FISCAL RECEIPT ===\n"
                + "Фіскальний номер: " + fiscalNumber + "\n"
                + "Загальна сума: " + totalAmount + " грн\n"
                + "ПДВ (20%): " + vatAmount + " грн";
    }
}
class WarehouseReport implements PrintableDocument {
    private final String reportName;
    private final int productsCount;
    public WarehouseReport(String reportName, int productsCount) {
        this.reportName = reportName;
        this.productsCount = productsCount;
    }
    @Override
    public String formatForPrinter() {
        return "=== WAREHOUSE REPORT ===\n"
                + "Назва звіту: " + reportName + "\n"
                + "Кількість товарів: " + productsCount;
    }
}
public class task36{
    public static void main(String[] args) {
        System.out.println("=== DOCUMENT PRINTING SYSTEM ===");
        FiscalReceipt receipt1 =
                new FiscalReceipt("FR-001", 1200.0);
        FiscalReceipt receipt2 =
                new FiscalReceipt("FR-002", 2500.0);
        WarehouseReport report1 =
                new WarehouseReport("Звіт за листопад", 150);
        WarehouseReport report2 =
                new WarehouseReport("Звіт про залишки", 85);
        PrintableDocument[] documents = {
                receipt1,
                report1,
                receipt2,
                report2
        };
        for (PrintableDocument document : documents) {
            System.out.println();
            System.out.println(document.formatForPrinter());
        }
    }
}

