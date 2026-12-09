package patronStrategy;

public class ReportService {

    private ReportStrategy strategy;

    public ReportService(ReportStrategy strategy) {
        this.strategy = strategy;
    }

    public String generateReport(String data) {
        if(strategy == null){
            throw new IllegalArgumentException("Strategy is null");
        }
        return strategy.generateReport(data);
    }


}
