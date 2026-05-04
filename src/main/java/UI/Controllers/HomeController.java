package UI.Controllers;

import java.time.LocalDate;
import java.util.Optional;

import Model.Transaction;
import Model.TransactionType;
import UI.Components.TransactionDialog;
import Service.SummaryService;
import Service.TransactionService;
import Service.VisualizationService;
import UI.Views.HomeView;
import UI.Views.TransactionView;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Dialog;
import javafx.scene.layout.BorderPane;

public class HomeController {
    
    private final HomeView homeView;
    private final BorderPane mainLayout;
    
    private final VisualizationService visualizationService;
    private final SummaryService summaryService;
    private final TransactionService transactionService;
    private TransactionType currentType;
    private int currentMonth;
    private int currentYear;

    public HomeController(HomeView homeView, BorderPane mainLayout){
        this.visualizationService = VisualizationService.getInstance();
        this.summaryService = SummaryService.getInstance();
        this.transactionService = TransactionService.getInstance();
        this.homeView = homeView;
        this.mainLayout = mainLayout;
        this.currentType = TransactionType.EXPENSE;
        this.currentMonth = LocalDate.now().getMonthValue();
        this.currentYear = LocalDate.now().getYear();

        initController();
        loadData();
    }

    private void initController(){
        homeView.getSwitchButton().setOnAction(event -> switchChart());
        homeView.getDetailsButton().setOnAction(event -> showTransactions());
        homeView.getAddButton().setOnAction(event -> addTransaction());
    }

    private void loadData(){
        PieChart chart = this.visualizationService.createMonthlySpendingChart(currentType, currentMonth, currentYear);
        this.homeView.setChart(chart);

        double total = this.summaryService.getMonthlyTotal(currentType, currentMonth, currentYear);
        this.homeView.setLabel("Total: " + total + " €");
    }

    private void switchChart(){
        this.currentType = (currentType == TransactionType.EXPENSE) 
            ? TransactionType.INCOME
            : TransactionType.EXPENSE;
        
        this.homeView.getSwitchButton().setText(
            currentType == TransactionType.EXPENSE ? "Income" : "Expense"
        );
        
        loadData();
    }

    private void showTransactions(){
        TransactionView transactionView = new TransactionView();
        new TransactionController(transactionView);
        mainLayout.setCenter(transactionView);
    }

    private void addTransaction(){ 
        Dialog<Transaction> transactionDialog = new TransactionDialog(this.currentType);
        Optional<Transaction> result = transactionDialog.showAndWait();
        if(result.isPresent()){
            this.transactionService.createTransaction(currentType, result.get().getAmount(), result.get().getCategoryId(), result.get().getAccountId(), result.get().getDescription());
        }

        loadData();
    }

    public void refrech(){
        loadData();
    }

}
