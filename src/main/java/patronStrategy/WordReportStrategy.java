package patronStrategy;

public class WordReportStrategy implements ReportStrategy {
    @Override
    public String generateReport(String data) {
        return """
                <docx-document>
                  <paragraph>%s</paragraph>
                </docx-document>
                """.formatted(data);
    }

    @Override
    public String getFormatName() {
        return "WORD";
    }
}
