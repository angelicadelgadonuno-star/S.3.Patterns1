package patronStrategy;

public class CsvReportStrategy implements ReportStrategy {
    @Override
    public String generateReport(String data) {
        StringBuilder stringBuilder = new StringBuilder("column1, column2\n");
        for (String line : data.split("\n")) {
            stringBuilder.append(line).append('\n');
        }
        return stringBuilder.toString();
    }

    @Override
    public String getFormatName() {
        return "CSV";
    }
}
