package UI.Views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.Chart;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ChartView extends VBox {
    
    private Button incomeButton;
    private Button expenseButton;
    private Button generalButton;
    private VBox chartContainer;

    public ChartView(){
        setFillWidth(true);
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        getStyleClass().add("main-container");

        // Creating the chart
        this.chartContainer = new VBox();
        chartContainer.setAlignment(Pos.CENTER);
        chartContainer.setMaxWidth(450);

        // Creating the Buttons
        this.incomeButton = new Button("Income");
        this.expenseButton = new Button("Expense");
        this.generalButton = new Button("General");
        HBox buttons = new HBox(20, incomeButton, expenseButton, generalButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        // Filling the layout
        getChildren().addAll(chartContainer, buttons);
    }

    public Button getIncomeButton(){ return this.incomeButton; }
    public Button getExpenseButton(){ return this.expenseButton; }
    public Button getGeneralButton(){ return this.generalButton; }

    public void setChart(Chart newChart){
        this.chartContainer.getChildren().setAll(newChart);
    }

}
