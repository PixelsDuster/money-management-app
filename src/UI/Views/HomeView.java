package UI.Views;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class HomeView extends VBox{

    private Label totalLabel;
    private Button switchButton;
    private Button detailsButton;
    private Button addButton;
    private PieChart chart;

    public HomeView(){
        setFillWidth(true);
        setAlignment(Pos.CENTER);
        setSpacing(20);
        setPadding(new Insets(20, 20, 20, 20));
        getStyleClass().add("main-container");

        // Creating the Pie Chart
        this.chart = new PieChart();
        HBox chartWrapper = new HBox(chart);
        chartWrapper.setAlignment(Pos.CENTER);
        chartWrapper.setMaxWidth(Double.MAX_VALUE);
        
        // Total label
        this.totalLabel = new Label();
        this.totalLabel.getStyleClass().add("total-label");
        HBox labelWrapper = new HBox(totalLabel);
        labelWrapper.setAlignment(Pos.CENTER);
        labelWrapper.setMaxWidth(Double.MAX_VALUE);

        // Creating the Buttons
        this.switchButton = new Button("Income");
        this.detailsButton = new Button("Details");
        this.addButton = new Button("Add");
        HBox buttons = new HBox(20, switchButton, detailsButton, addButton);
        buttons.setAlignment(Pos.CENTER);
        buttons.setMaxWidth(Double.MAX_VALUE);

        // Filling the layout
        getChildren().addAll(chartWrapper, labelWrapper, buttons);
    }

    public Button getSwitchButton(){ return this.switchButton; }
    public Button getDetailsButton(){ return this.detailsButton; }
    public Button getAddButton(){ return this.addButton; }

    public void setLabel(String text){
        this.totalLabel.setText(text);
    }

    public void setChart(PieChart newChart){
        this.chart.setData(newChart.getData());
        this.chart.setTitle(newChart.getTitle());
    }
}