package patronStrategy;

public class HtmlReportStrategy implements ReportStrategy {

    @Override
    public String generateReport(String data) {
        return """
                <!DOCTYPE html>
                <html>
                    <head><title>Report</title></head>
                    <body>
                        <h1>Report</h1>;
                        <pre>%s</pre>
                      </body>
                      </html>
                """.formatted(data);
    }

    @Override
    public String getFormatName() {
        return "HTML";
    }
}
