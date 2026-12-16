package BallsGuiWithSettings;

import java.util.Random;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

	private static final int ELEMENT_WIDTH = 180;

	private int width = 720;
	private int height = 480;

	private Ball[] balls;
	private boolean[] reservedBall;
	
	private int NUMBER_OF_THREADS = 100;
	private StressGenerator[] stressThreads = new StressGenerator[NUMBER_OF_THREADS];
	private boolean stressTestIsRunning = false;
	
	private static final int MAX_BALLS = 10;
	private Random rand = new Random();

	private Canvas panel;

	private Scene scene;
	private GridPane mainGrid;
	private GridPane leftGrid;
	private GridPane rightGrid;

	private Button add;
	private ComboBox<String> selectBall;
	private Button pause;
	private Slider prioritySlider;
	private Button kill;
	private Slider speedSlider;
	
	private Button stress;
	
	public static void main(String[] args) {
		launch(args);
	}

	@SuppressWarnings("static-access")
	@Override
	public void start(Stage primaryStage) throws Exception {

		mainGrid = new GridPane();
		leftGrid = new GridPane();
		rightGrid = new GridPane();
		scene = new Scene(mainGrid, this.width, this.height);
		mainGrid.add(leftGrid, 0, 0);
		mainGrid.add(rightGrid, 1, 0);

		panel = new Canvas(460, 460);
		rightGrid.add(panel, 0, 0);
		panel.getGraphicsContext2D().setFill(Color.WHITE);
		panel.getGraphicsContext2D().fillRect(0, 0, this.panel.getWidth(), this.panel.getHeight());

		add = new Button("Add");
		add.setPrefWidth(ELEMENT_WIDTH);
		add.setOnAction(e -> addBall());
		leftGrid.add(add, 0, 0);

		selectBall = new ComboBox<String>();
		selectBall.setPrefWidth(ELEMENT_WIDTH);
		leftGrid.add(selectBall, 0, 1);
		selectBall.valueProperty().addListener((observeable, oldValue, newValue) -> {
			selectBallChange();
		});

		pause = new Button("Pause");
		leftGrid.add(pause, 0, 2);
		pause.setOnAction(e -> pauseBall());
		pause.setPrefWidth(ELEMENT_WIDTH);

		prioritySlider = new Slider();
		prioritySlider.setMin(Thread.MIN_PRIORITY);
		prioritySlider.setMax(Thread.MAX_PRIORITY);
		prioritySlider.setValue(55);
		prioritySlider.setShowTickLabels(false);
		prioritySlider.setShowTickMarks(false);
		prioritySlider.setMajorTickUnit(1);
		prioritySlider.setMinorTickCount(1);
		prioritySlider.setBlockIncrement(1);
		leftGrid.add(prioritySlider, 0, 3);
		prioritySlider.setPrefWidth(ELEMENT_WIDTH);
		prioritySlider.valueProperty().addListener(new ChangeListener<Number>() {
			public void changed(ObservableValue<? extends Number> ov, Number old_val, Number newValue) {
				int index = Integer.parseInt(selectBall.getValue().replaceAll("[^\\d:]", "")) - 1;
				balls[index].setBallPriority(newValue.intValue());
			}
		});

		kill = new Button("Kill");
		leftGrid.add(kill, 0, 4);
		kill.setOnAction(e -> killBall());
		kill.setPrefWidth(ELEMENT_WIDTH);
		speedSlider = new Slider();
		speedSlider.setMin(10);
		speedSlider.setMax(110);
		speedSlider.setValue(55);
		speedSlider.setShowTickLabels(false);
		speedSlider.setShowTickMarks(false);
		speedSlider.setMajorTickUnit(1);
		speedSlider.setMinorTickCount(1);
		speedSlider.setBlockIncrement(1);
		leftGrid.add(speedSlider, 0, 5);
		speedSlider.setPrefWidth(ELEMENT_WIDTH);
		speedSlider.valueProperty().addListener(new ChangeListener<Number>() {
			public void changed(ObservableValue<? extends Number> ov, Number old_val, Number newValue) {
				int index = Integer.parseInt(selectBall.getValue().replaceAll("[^\\d:]", "")) - 1;
				Ball ball = balls[index];
				ball.setSleepTime(newValue.intValue());
			}
		});

		pause.setVisible(false);
		kill.setVisible(false);
		selectBall.setVisible(false);
		prioritySlider.setVisible(false);
		speedSlider.setVisible(false);

		stress = new Button("Generate " + NUMBER_OF_THREADS + " Threads");
		leftGrid.add(stress, 0, 6);
		stress.setOnAction(e ->{
			if(stressTestIsRunning){
				stress.setDisable(true);
				for(int i = 0; i < stressThreads.length; i++){
					if(stressThreads[i].isAlive())stressThreads[i].kill();
					System.out.println("[" + i + "]");
				}
				stressTestIsRunning = false;
				stress.setDisable(false);
				stress.setText("Generate " + NUMBER_OF_THREADS + " Threads");
			}else{
				stress.setDisable(true);
				for(int i = 0; i < stressThreads.length; i++){
					stressThreads[i] = new StressGenerator();
					stressThreads[i].start();
					System.out.println("[" + i + "]");
				}
				stressTestIsRunning = true;
				stress.setDisable(false);
				stress.setText("Kill " + NUMBER_OF_THREADS + " Threads");
			}
		});
		
		
		leftGrid.setPadding(new Insets(10, 10, 10, 10));
		leftGrid.setMargin(add, new Insets(0, 0, 10, 10));
		leftGrid.setMargin(pause, new Insets(0, 0, 10, 10));
		leftGrid.setMargin(kill, new Insets(0, 0, 10, 10));
		leftGrid.setMargin(selectBall, new Insets(0, 0, 10, 10));
		leftGrid.setMargin(prioritySlider, new Insets(0, 0, 10, 10));
		leftGrid.setMargin(speedSlider, new Insets(0, 0, 10, 10));
		rightGrid.setMargin(panel, new Insets(10, 0, 0, 0));
		
		balls = new Ball[MAX_BALLS];
		reservedBall = new boolean[MAX_BALLS];
		for (int i = 0; i < MAX_BALLS; i++) {
			balls[i] = null;
			reservedBall[i] = false;
		}

		primaryStage.setScene(scene);
		primaryStage.show();

		primaryStage.setOnCloseRequest(e -> {
			for (int i = 0; i < MAX_BALLS; i++) {
				if (balls[i] != null)
					balls[i].pleaseStop();
			}
		});
	}

	private void selectBallChange() {
		int index = Integer.parseInt(selectBall.getValue().replaceAll("[^\\d:]", "")) - 1;
		if (index == -1) return;
		boolean isInPause = balls[index].getPause();
		if (isInPause) {
			pause.setText("Resume");
		} else {
			pause.setText("Pause");
		}
		prioritySlider.setValue(balls[index].getPriority());
		speedSlider.setValue(balls[index].getSleepTime());
	}

	private void addBall() {
		for (int i = 0; i < MAX_BALLS; i++) {
			if (!reservedBall[i]) {
				balls[i] = new Ball(panel);
				balls[i].start();
				balls[i].setDiameter(40);
				balls[i].setBallPriority(Thread.NORM_PRIORITY);
				balls[i].setColor(Color.rgb(rand.nextInt(255), rand.nextInt(255), rand.nextInt(255), 1));
				balls[i].setLabel("Ball[" + (i + 1) + "]");
				balls[i].setSleepTime(10);
				reservedBall[i] = true;
				selectBall.getItems().add(i, "Ball " + (i + 1));
				selectBall.getSelectionModel().select(i);
				pause.setText("Pause");
				updatePrioritySlider(balls[i]);
				speedSlider.setValue(balls[i].getSleepTime());
				break;
			}
		}

		short i = 0;
		for (boolean test : reservedBall) {
			if (test)
				i++;
		}
		if (i == MAX_BALLS) {
			add.setDisable(true);
		} else if (i > 0) {
			pause.setVisible(true);
			kill.setVisible(true);
			selectBall.setVisible(true);
			prioritySlider.setVisible(true);
			speedSlider.setVisible(true);
		}
	}

	private void killBall() {
		int ArrayIndex = Integer.parseInt(selectBall.getValue().replaceAll("[^\\d:]", "")) - 1;
		int ListIndex = selectBall.getItems().indexOf(selectBall.getValue());
		balls[ArrayIndex].setPause(false);
		balls[ArrayIndex].pleaseStop();
		reservedBall[ArrayIndex] = false;
		selectBall.getItems().remove(ListIndex);
		short i = 0;
		for (boolean test : reservedBall) {
			if (test)
				i++;
		}

		if (i == 0) {
			pause.setVisible(false);
			kill.setVisible(false);
			selectBall.setVisible(false);
			prioritySlider.setVisible(false);
			speedSlider.setVisible(false);
		} else if (i == 9) {
			add.setDisable(false);
		}
	}

	private void pauseBall() {
		int index = selectBall.getItems().indexOf(selectBall.getValue());
		if (balls[index].getPause()) {
			balls[index].setPause(false);
			pause.setText("Pause");
		} else {
			balls[index].setPause(true);
			pause.setText("Resume");
		}
	}

	private void updatePrioritySlider(Ball ball) {
		prioritySlider.setValue(ball.getPriority());
	}
}
