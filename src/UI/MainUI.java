package UI;

import UI.Views.*;
import UI.Controllers.*;
import UI.Components.SideBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

public class MainUI{

    public static Pane getMainLayout(){
        BorderPane mainLayout = new BorderPane();

        // Create and setup the Sidebar
        SideBar sidebar = new SideBar();
        new SideBarController(sidebar, mainLayout);
        mainLayout.setLeft(sidebar);

        // Create and setup Home view
        HomeView homeView = new HomeView();
        new HomeController(homeView, mainLayout);
        mainLayout.setCenter(homeView);

        return mainLayout;
    }
    
}
