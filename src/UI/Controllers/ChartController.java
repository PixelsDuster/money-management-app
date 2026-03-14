package UI.Controllers;

import Model.TransactionType;
import Service.VisualizationService;
import UI.Views.ChartView;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.StackedBarChart;

public class ChartController {

    private final VisualizationService visualizatinoService;
    private ChartView chartView;
    
    public ChartController(ChartView chartView){
        this.chartView = chartView;
        this.visualizatinoService = VisualizationService.getInstance();

        initController();
        showGeneralChart();
    }

    private void initController(){
        chartView.getIncomeButton().setOnAction(event -> showIncomeChart());
        chartView.getExpenseButton().setOnAction(event -> showExpenseChart());
        chartView.getGeneralButton().setOnAction(event -> showGeneralChart());
    }

    private void showIncomeChart(){
        StackedBarChart<String, Number> chart = this.visualizatinoService.createTransactionTypeChart(TransactionType.INCOME);
        this.chartView.setChart(chart); 
    }

    private void showExpenseChart(){
        StackedBarChart<String, Number> chart = this.visualizatinoService.createTransactionTypeChart(TransactionType.EXPENSE);
        this.chartView.setChart(chart); 
    }

    private void showGeneralChart(){
        BarChart<String, Number> chart = this.visualizatinoService.compareIncomeExpense();
        this.chartView.setChart(chart);
    }

}
