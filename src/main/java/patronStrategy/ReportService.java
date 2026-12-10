package patronStrategy;

public class ReportService {

    private final ReportStrategy strategy;

    public ReportService(ReportStrategy strategy) {
        if(strategy == null){
            throw new IllegalArgumentException("Strategy is null");
        }
        this.strategy = strategy;
    }

    public String generateReport(String data) {
        return strategy.generateReport(data);
    }


}
