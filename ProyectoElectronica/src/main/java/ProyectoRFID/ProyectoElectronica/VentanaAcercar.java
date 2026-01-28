package ProyectoRFID.ProyectoElectronica;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaAcercar {

	 private String codigo;
	 public String getCodigo() {
		return codigo;
	}

	 public void setCodigo(String codigo) {
		 this.codigo = codigo;
	 }



	 Label statusLabel = new Label("Esperando tarjeta...");
	 
	 
	 
	 
	public Label getStatusLabel() {
		return statusLabel;
	}

	 public void setStatusLabel(Label statusLabel) {
		 this.statusLabel = statusLabel;
	 }



	


	public  Scene EscenaAcercar(Stage stage, App app) {
		Listener listener = new Listener();
		statusLabel.setId("statusLabel");
		listener.iniciarLecturaSerial(stage,app);
		VBox containerP = new VBox();
		VBox volver = new VBox();
		HBox container = new HBox();
		container.setId("container");
		VBox left = new VBox();
		left.setId("left");
		VBox right = new VBox();
		right.setId("right");
		Label l1= new Label("Porfavor acerce la tarjeta del usuario");
		l1.setId("l2");
		l1.setWrapText(true);
		left.getChildren().addAll(l1, statusLabel);
		container.getChildren().addAll(left,right);
		Button btn_volver = new Button("Volver");
				
		volver.getChildren().add(btn_volver);
		
		containerP.setId("containerP");
		
		
		containerP.getChildren().addAll(volver,container);
		
		containerP.setAlignment(Pos.CENTER);
		
		Scene scene = new Scene(containerP,1600,800);
    	scene.getStylesheets().add(
                getClass().getResource("app.css")
                        .toExternalForm()
            );
    	
    	btn_volver.setOnAction(e -> {
    		Scene escena = app.EscenaPrincipal(stage); 
            stage.setScene(escena);
            stage.setMaximized(true);
            
        });
    	
    	return scene;
		
	}
	
}
