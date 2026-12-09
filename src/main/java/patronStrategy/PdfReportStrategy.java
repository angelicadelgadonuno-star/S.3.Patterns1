package patronStrategy;

public class PdfReportStrategy implements ReportStrategy {
    @Override
    public String generateReport(String data) {
        return "PDF_STREAM_START\n" + data + "\nPDF_STREAM_END";
    }

    @Override
    public String getFormatName() {
        return "PDF";
    }
}
