package patronStrategy;

public class JsonReportStrategy implements ReportStrategy {

    @Override
    public String generateReport(String data) {
        return """
                {
                    "report": {
                      "content": "%s"
                      }
                    }
                """.formatted(escape(data));
    }

    private String escape(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    @Override
    public String getFormatName() {
        return "JSON";
    }
}
