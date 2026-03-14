package UI.Controllers;

import UI.Components.SideBar;
import UI.Views.CategoryView;
import UI.Views.ChartView;
import UI.Views.HomeView;
import UI.Views.AccountView;
import javafx.scene.layout.BorderPane;

public class SideBarController {
    
    private final SideBar sideBar;
    private final BorderPane mainLayout;
    private HomeView homeView;
    private HomeController homeController;
    private CategoryView categoryView;
    private AccountView accountView;
    private ChartView chartView;
    

    public SideBarController(SideBar sideBar, BorderPane mainLayout){
        this(sideBar, mainLayout, null);
    }

    public SideBarController(SideBar sideBar, BorderPane mainLayout, HomeView homeView){
        this.sideBar = sideBar;
        this.mainLayout = mainLayout;
        this.homeView = homeView;

        initController();
    }

    private void initController(){
        sideBar.getHomeBtn().setOnAction(event -> showHome());
        sideBar.getCategoriesBtn().setOnAction(event -> showCategories());
        sideBar.getAccountsBtn().setOnAction(event -> showAccounts());
        sideBar.getChartsBtn().setOnAction(event -> showCharts());
    }

    private void showHome(){
        if(this.homeView == null){
            this.homeView = new HomeView();
            this.homeController = new HomeController(homeView, mainLayout);
        }
        this.homeController.refrech();
        mainLayout.setCenter(homeView);
    }

    private void showCategories(){
        if(this.categoryView == null){
            this.categoryView = new CategoryView();
            new CategoryController(categoryView);
        }
        mainLayout.setCenter(categoryView);
    }

    private void showAccounts(){
        if(this.accountView == null){
            this.accountView = new AccountView();
            new AccountController(accountView);
        }
        mainLayout.setCenter(accountView);
    }

    private void showCharts(){
        if(this.chartView == null){
            this.chartView = new ChartView();
            new ChartController(chartView);
        }
        mainLayout.setCenter(chartView);
    }

}
