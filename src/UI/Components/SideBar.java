package UI.Components;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class SideBar extends VBox{

    private Button homeBtn;
    private Button categoriesBtn;
    private Button accountsBtn;
    private Button chartsBtn;

    public SideBar(){
        
        setPrefWidth(170);
        setPadding(new Insets(20, 20, 20, 20));
        setSpacing(20);
        getStyleClass().add("main-container");

        // Define & Style Buttons
        this.homeBtn = new Button("_Home");
        homeBtn.setMnemonicParsing(true);

        this.categoriesBtn = new Button("_Categories");
        categoriesBtn.setMnemonicParsing(true);

        this.accountsBtn = new Button("_Accounts");
        accountsBtn.setMnemonicParsing(true);

        this.chartsBtn = new Button("_Graphs");
        chartsBtn.setMnemonicParsing(true);

        
        // Add buttons to sidebar
        getChildren().addAll(homeBtn, categoriesBtn, accountsBtn, chartsBtn);
    }

    public Button getHomeBtn(){ return this.homeBtn; }
    public Button getCategoriesBtn(){ return this.categoriesBtn; }
    public Button getAccountsBtn(){ return this.accountsBtn; }
    public Button getChartsBtn(){ return this.chartsBtn; }
}
