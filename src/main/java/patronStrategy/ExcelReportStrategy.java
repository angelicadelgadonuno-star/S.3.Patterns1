package patronStrategy;

public class ExcelReportStrategy implements ReportStrategy {
    @Override
    public String generateReport(String data) {
        return """
                <xlsx-workbook>
                  <sheet name="Informe">
                    <row><cell>%s</cell></row>
                  </sheet>
                </xlsx-workbook>
                """.formatted(data);
    }

    @Override
    public String getFormatName() {
        return "EXCEL";
    }
}
