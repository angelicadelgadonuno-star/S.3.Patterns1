package patronStrategy;

public class XmlReportStrategy implements ReportStrategy {

    @Override
    public String generateReport(String data) {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <report>
                  <content>%s</content>
                </report>
                """.formatted(data);
    }

    @Override
    public String getFormatName() {
        return "XML";
    }
}
