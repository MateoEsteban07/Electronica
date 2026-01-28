package ProyectoRFID.ProyectoElectronica;

import java.util.ArrayList;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * JavaFX App
 */
public class App extends Application {

	private VentanaAcercar ventanaAcercar = new VentanaAcercar();
	private VentanaIngresar ventanaIngresar = new VentanaIngresar();
	private VentanaMostrar ventanaMostrar = new VentanaMostrar();
	private ArrayList<Usuario> usuarios = new ArrayList();
	
	
	

	public VentanaMostrar getVentanaMostrar() {
		return ventanaMostrar;
	}

	public void setVentanaMostrar(VentanaMostrar ventanaMostrar) {
		this.ventanaMostrar = ventanaMostrar;
	}

	public ArrayList<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(ArrayList<Usuario> usuarios) {
		this.usuarios = usuarios;
	}

	public VentanaAcercar getVentanaAcercar() {
		return ventanaAcercar;
	}
	
    public VentanaIngresar getVentanaIngresar() {
		return ventanaIngresar;
	}

	public void setVentanaIngresar(VentanaIngresar ventanaIngresar) {
		this.ventanaIngresar = ventanaIngresar;
	}

	public void setVentanaAcercar(VentanaAcercar ventanaAcercar) {
		this.ventanaAcercar = ventanaAcercar;
	}

	@Override
    public void start(Stage stage) {
     

      
        stage.setScene(EscenaPrincipal(stage));
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
    
    public  Scene EscenaPrincipal(Stage stage) {
    	
    	
    	VBox vbox1 = new VBox();
    	vbox1.setId("vbox-top");
    	VBox vbox2 = new VBox();
    	vbox2.setId("vbox-container");
    	HBox vbox3 = new HBox();
    	vbox3.setId("vbox-containerH");
    	VBox vbox4 = new VBox();
    	vbox4.setId("vbox-left");
    	VBox vbox5 = new VBox();
    	vbox5.setId("vbox-right");
    	VBox vbox6 = new VBox();
    	vbox6.setId("vbox-title");
    	VBox vbox8 = new VBox();
    	vbox8.setId("vbox-subtitle");
    	HBox vbox7 = new HBox();
    	vbox7.setId("vbox-buttons");
    	VBox root = new VBox();
    	
    	
    	
    	Label top = new Label("Fundamentos de Electronica");
    	Label title = new Label("REGISTRO RFID");
    	Label subtitle = new Label("Registro inteligente, acceso seguro");
    	Button btn_registrar = new Button("Registrar Usarios");
    	Button btn_lista = new Button("Tomar Asistencia");
    	
    	vbox6.getChildren().add(title);
    	vbox8.getChildren().add(subtitle);
    	vbox1.getChildren().add(top);
    	vbox7.getChildren().addAll(btn_registrar, btn_lista);
    	vbox4.getChildren().addAll(vbox6,vbox8,vbox7);
    	vbox3.getChildren().addAll(vbox4,vbox5);
    	vbox2.getChildren().add(vbox3);
    	root.getChildren().addAll(vbox1, vbox3);
    	
    	
    	HBox.setHgrow(vbox5, Priority.ALWAYS);
    	vbox5.setMaxWidth(Double.MAX_VALUE);
    	HBox.setHgrow(vbox5, Priority.ALWAYS);
    	VBox.setVgrow(vbox3, Priority.ALWAYS);
    	VBox.setVgrow(vbox5, Priority.ALWAYS);

    	vbox5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
    	
    	
    	btn_registrar.setOnAction(e -> {
    		Scene escena = ventanaAcercar.EscenaAcercar(stage, this); 
            stage.setScene(escena);
            stage.setMaximized(true);
            
        });
    	
    	btn_lista.setOnAction(e -> {
    		Scene escena = ventanaMostrar.EscenaMostrar(stage, this); 
            stage.setScene(escena);
            stage.setMaximized(true);
            
        });
    	
    	Scene scene = new Scene(root,1600,800);
    	scene.getStylesheets().add(
                getClass().getResource("app.css")
                        .toExternalForm()
            );
    	
    	return scene;
    }

}