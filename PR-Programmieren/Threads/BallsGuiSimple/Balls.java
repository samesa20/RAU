package BallsGuiSimple;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Balls extends Application {
	
	private Button go1Button, go2Button, stop1Button, stop2Button;
	private Canvas panel1, panel2;
	private GraphicsContext gc;
	private ArrayList<Ball> balls1 = new ArrayList<Ball>();
	private ArrayList<Ball> balls2 = new ArrayList<Ball>();
	
	public static void main(String[] args){
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) {
		FlowPane flowPanel = new FlowPane();
		Scene scene = new Scene(flowPanel, 500, 150);
		
		go1Button = new Button("go 1");
		flowPanel.getChildren().add(go1Button);
		go1Button.setOnAction(e -> {
			actionPerformed(e);
		});
		
		stop1Button = new Button("stop 1");
		flowPanel.getChildren().add(stop1Button);
		stop1Button.setOnAction(e -> {
			actionPerformed(e);
		});
		
		panel1 = new Canvas(100, 100);
		gc = panel1.getGraphicsContext2D();
		gc.setFill(Color.WHITE);
		gc.fillRect(0, 0, panel1.getWidth(), panel1.getHeight());
		flowPanel.getChildren().add(panel1);
		
		panel2 = new Canvas(100, 100);
		gc = panel2.getGraphicsContext2D();
		gc.setFill(Color.WHITE);
		gc.fillRect(0, 0, panel2.getWidth(), panel2.getHeight());
		flowPanel.getChildren().add(panel2);
		
		go2Button = new Button("go 2");
		flowPanel.getChildren().add(go2Button);
		go2Button.setOnAction(e -> {
			actionPerformed(e);
		});
		
		stop2Button = new Button("stop 2");
		flowPanel.getChildren().add(stop2Button);
		stop2Button.setOnAction(e -> {
			actionPerformed(e);
		});
		
		FlowPane.setMargin(panel1, new Insets(10, 10, 10, 10));
		FlowPane.setMargin(panel2, new Insets(10, 10, 10, 10));
		
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	
	public void actionPerformed(ActionEvent event){
		if(event.getSource() == go1Button){
			Ball ball = new Ball(panel1);
			ball.start();
			balls1.add(ball);
		}
		
		if(event.getSource() == go2Button){
			Ball ball = new Ball(panel2);
			ball.start();
			balls2.add(ball);			
		}
		
		if(event.getSource() == stop1Button){
				if(balls1.size() > 0) {
					Ball ball = balls1.get(balls1.size()-1);
					balls1.remove(ball);
					ball.pleaseStop();
				}
		}
		
		if(event.getSource() == stop2Button){
				if(balls2.size() > 0) {
					Ball ball = balls2.get(balls2.size()-1);
					balls2.remove(ball);
					ball.pleaseStop();
				}
			}
	}
}
