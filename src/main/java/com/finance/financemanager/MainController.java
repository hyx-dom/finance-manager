package com.finance.financemanager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.Scene;
public class MainController {
    @FXML
    private Button startButton;
    @FXML
    private Button exitButton;
    @FXML
    private void handleStartButton()
    {
        System.out.println("开始记账按钮被点击了！");
    }
    @FXML
    private void handleExitButton(ActionEvent event)
    {
        javafx.scene.Node source=(javafx.scene.Node)event.getSource();//获取触发时间的按钮
        Scene scene=source.getScene();//获取按钮所在的场景
        Stage stage=(Stage)scene.getWindow();//获取场景所在的窗口
        stage.close();
        System.out.println("退出按钮被点击了！");
    }
}
