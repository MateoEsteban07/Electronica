package ProyectoRFID.ProyectoElectronica;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaIngresar {

	public  Scene EscenaIngresar(Stage stage, App app) {
		
		String codigo = app.getVentanaAcercar().getCodigo();
		
		VBox containerP = new VBox();
		VBox volver = new VBox();
		VBox confirmar = new VBox();
		VBox containerLeft = new VBox();
		HBox container = new HBox();
		container.setId("container");
		VBox left = new VBox();
		left.setId("left");
		VBox right = new VBox();
		right.setId("right2");
		Label l1= new Label("Ingrese el nombre del usuario");
	
		TextField nombre = new TextField();
		l1.setId("l1");
		l1.setWrapText(true);
		left.getChildren().addAll(l1, nombre);
		containerLeft.getChildren().addAll( left, confirmar);
		containerLeft.setAlignment(Pos.CENTER);
		container.getChildren().addAll(containerLeft,right);
		Button btn_volver = new Button("Volver");
		Button btn_confirmar = new Button("Confirmar");
		btn_confirmar.setId("btn_confirmar");
				
		volver.getChildren().add(btn_volver);
		confirmar.getChildren().add(btn_confirmar);
		confirmar.setAlignment(Pos.CENTER);
		
		containerP.setId("containerP");
		
		
		containerP.getChildren().addAll(volver,container);
		
		containerP.setAlignment(Pos.CENTER);
		
		Scene scene = new Scene(containerP,1600,800);
    	scene.getStylesheets().add(
                getClass().getResource("app.css")
                        .toExternalForm()
            );
    	
    	btn_volver.setOnAction(e -> {
    		Scene escena = app.getVentanaAcercar().EscenaAcercar(stage, app); 
            stage.setScene(escena);
            stage.setMaximized(true);
            
        });
    	
    	btn_confirmar.setOnAction(e -> {
    		app.getUsuarios().add(new Usuario(codigo,nombre.getText()));
    		mostrarAlertaUsuarioCreado();
    		Scene escena = app.EscenaPrincipal(stage); 
            stage.setScene(escena);
            stage.setMaximized(true);
            
        });
    	
    	return scene;
		
	}
	
	
	public void mostrarAlertaUsuarioCreado() {
	    Alert alert = new Alert(AlertType.INFORMATION);
	    alert.setTitle("Usuario creado");
	    alert.setHeaderText(null);
	    alert.setContentText("El usuario se ha generado correctamente.");

	    alert.showAndWait();
	}
}
