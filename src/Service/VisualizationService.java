package Service;

import java.time.LocalDate;
import java.util.Map;

import Model.Category;
import Model.TransactionType;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.Chart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

public class VisualizationService {
    
    private static VisualizationService service = null;
    private final SummaryService summaryService;
    private final Map<Integer, String> months = Map.ofEntries(
        Map.entry(1, "January"),
        Map.entry(2, "February"),
        Map.entry(3, "March"),
        Map.entry(4, "April"),
        Map.entry(5, "May"),
        Map.entry(6, "June"),
        Map.entry(7, "July"),
        Map.entry(8, "August"),
        Map.entry(9, "September"),
        Map.entry(10, "October"),
        Map.entry(11, "November"),
        Map.entry(12, "December")
    );

    private VisualizationService() {
        this.summaryService = SummaryService.getInstance();
    }

    public static VisualizationService getInstance() {
        if(service == null){
            service = new VisualizationService();
        }
        return service;
    }

    /*
     * Creates a pie chart representing total spending or income for a given month.
     */
    public PieChart createMonthlySpendingChart(TransactionType type, int month, int year){
        Map<Category, Double> orderedCategoriesWithAmounts = (type == TransactionType.EXPENSE) ? summaryService.getMonthlyExpenseSummary(month, year) 
                                                                                               : summaryService.getMonthlyIncomeSummary(month, year); 
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        orderedCategoriesWithAmounts.forEach((key, value) -> {  
            pieData.add(new PieChart.Data(key.getName(), value));
        });
        PieChart pChart = new PieChart(pieData);
        pChart.setTitle(type == TransactionType.EXPENSE ? "Monthly Expenses" : "Monthly Income");
        return pChart;
    }

    /*
     * Generate stacked bar chart: spending or income by mounth for a year
     */
    public StackedBarChart<String, Number> createTransactionTypeChart(TransactionType type){
        int year = LocalDate.now().getYear();
        int startMonth = 1;
        int endMonth = LocalDate.now().getMonthValue();
        // Create the Axises
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel(type == TransactionType.EXPENSE ? "Expenses" : "Income");
        // Create the Chart
        StackedBarChart<String, Number> sbChart = new StackedBarChart<>(xAxis, yAxis);
        sbChart.setTitle(type == TransactionType.EXPENSE ? "Expenses by Month" : "Income by Month");
        // Prepare the Series Objects
        for(int month = startMonth; month <= endMonth; month++){
            // Create current Month-Series
            XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
            dataSeries.setName(this.months.get(month));
            // Add data to Series
            Map<Category, Double> orderedCategoriesWithAmounts = (type == TransactionType.EXPENSE) ? summaryService.getMonthlyExpenseSummary(month, year) 
                                                                                                   : summaryService.getMonthlyIncomeSummary(month, year);
            orderedCategoriesWithAmounts.forEach((key, value) -> {  
                dataSeries.getData().add(new XYChart.Data<>(key.getName(), value));
            });
            // add Series to the Chart
            sbChart.getData().add(dataSeries);
        }
        
        return sbChart;
    }

    /*
     * Generate Grouped bar: income vs expenses over time.
     */
    public BarChart<String, Number> compareIncomeExpense(){
        int year = LocalDate.now().getYear();
        int startMonth = 1;
        int endMonth = LocalDate.now().getMonthValue();
        // Create the Axises
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Month");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Amount");
        // Create the Chart
        BarChart<String, Number> bChart = new BarChart<>(xAxis, yAxis);
        bChart.setTitle("Income VS. Expenses");
        // Create current Month-Series
        XYChart.Series<String, Number> incomeSeries = new XYChart.Series<>();
        incomeSeries.setName("Income");
        XYChart.Series<String, Number> expensesSeries = new XYChart.Series<>();
        expensesSeries.setName("Expenses");
        // Prepare the Series Objects
        for(int month = startMonth; month <= endMonth; month++){
            // Add data to Series
            Double monthlyExpense = summaryService.getMonthlyExpenseSummary(month, year)
                                                    .values()
                                                    .stream()
                                                    .mapToDouble(value -> value.doubleValue())
                                                    .sum();
            Double monthlyIncome = summaryService.getMonthlyIncomeSummary(month, year)
                                                    .values()
                                                    .stream()
                                                    .mapToDouble(value -> value.doubleValue())
                                                    .sum();
            incomeSeries.getData().add(new XYChart.Data<>(this.months.get(month), monthlyIncome));
            expensesSeries.getData().add(new XYChart.Data<>(this.months.get(month), monthlyExpense));
        }
        bChart.getData().add(incomeSeries);
        bChart.getData().add(expensesSeries);
        return bChart;
    }

}
