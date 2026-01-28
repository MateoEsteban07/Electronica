package ProyectoRFID.ProyectoElectronica;

import java.util.ArrayList;
import java.util.Iterator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaMostrar {

	 Label statusLabel = new Label("Esperando tarjeta...");
	 
	 
	 
	 
	public Label getStatusLabel() {
		return statusLabel;
	}

	 public void setStatusLabel(Label statusLabel) {
		 this.statusLabel = statusLabel;
	 }
	 
	 private String codigo;
	 public String getCodigo() {
		return codigo;
	}

	 public void setCodigo(String codigo) {
		 this.codigo = codigo;
	 }

	
	public Scene EscenaMostrar(Stage stage, App app) {
		Listener listener = new Listener();
		statusLabel.setId("statusLabel");
		ArrayList<Usuario> usuarios= app.getUsuarios();
		
		VBox containerP = new VBox();
		containerP.setId("containerP2");
		Iterator<Usuario> iterator2 = usuarios.iterator();
		while(iterator2.hasNext()){
			VBox vbox =  new VBox();
			vbox.setId("usuarioVB");
			Usuario u = iterator2.next();
			Label label = new Label(u.getNombre());
			vbox.getChildren().add(label);
			containerP.getChildren().add(vbox);
		}
		

		listener.iniciarLecturaSerial2(stage, app, codigosLeidos -> {

		    System.out.println("Códigos leídos: " + codigosLeidos);

		    // Recorremos cada código leído en los 10 segundos
		    for (String codigoLeido : codigosLeidos) {

		        System.out.println("El código a buscar es: " + codigoLeido);

		        for (Usuario u : usuarios) {

		            System.out.println("El código a comparar es: " + u.getCodigo());

		            if (u.getCodigo().equals(codigoLeido)) {

		                String nombre = u.getNombre();

		                for (Node node : containerP.getChildren()) {

		                    if (node instanceof VBox) {

		                        VBox vbox = (VBox) node;
		                        Label label = (Label) vbox.getChildren().get(0);

		                        System.out.println("Nombre en la UI: " + label.getText());
		                        System.out.println("Nombre del usuario: " + nombre);

		                        if (label.getText().equals(nombre)) {
		                            vbox.getStyleClass().add("presente");
		                        }
		                    }
		                }
		            }
		        }
		    }
		});
		
		containerP.setAlignment(Pos.CENTER);
		Scene scene = new Scene(containerP,1600,800);
    	scene.getStylesheets().add(
                getClass().getResource("app.css")
                        .toExternalForm()
            );
		return scene;
	}
	
	
}
