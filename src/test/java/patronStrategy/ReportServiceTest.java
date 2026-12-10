package patronStrategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ReportServiceTest {

    private static final String DATA = "name,age\nAna,30\nLuis,25";

    @ParameterizedTest
    @MethodSource("strategies")
    void shouldGenerateReportWithAnyStrategy(ReportStrategy strategy) {
        assertFalse(new ReportService(strategy).generateReport(DATA).isBlank());
    }

    static Stream<ReportStrategy> strategies() {
        return Stream.of(
                new HtmlReportStrategy(), new JsonReportStrategy(),
                new XmlReportStrategy(), new PdfReportStrategy(),
                new CsvReportStrategy(), new ExcelReportStrategy(),
                new WordReportStrategy()
        );
    }

    @Test
    void nullStrategy_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new ReportService(null));
    }

    @Test
    void newStrategy_canBeAddedWithoutTouchingService() {
        ReportStrategy markdown = data -> "# Informe\n\n" + data;
        assertTrue(new ReportService(markdown).generateReport(DATA).startsWith("# Informe"));
    }
}