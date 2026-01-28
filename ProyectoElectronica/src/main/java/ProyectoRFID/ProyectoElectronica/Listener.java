package ProyectoRFID.ProyectoElectronica;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.fazecast.jSerialComm.SerialPort;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.function.Consumer;

public class Listener {
    
    private Thread serialThread;
    private volatile boolean running = true;
    private SerialPort arduino;
    
    public void iniciarLecturaSerial(Stage stage, App app) {
        serialThread = new Thread(() -> {
            
            arduino = SerialPort.getCommPort("COM3");
            
            arduino.setComPortParameters(9600, 8, 1, SerialPort.NO_PARITY);
            arduino.setComPortTimeouts(SerialPort.TIMEOUT_READ_BLOCKING, 2000, 0);
            
            if (!arduino.openPort()) {
                System.out.println(" Error al abrir COM3");
                Platform.runLater(() -> 
                    app.getVentanaAcercar().getStatusLabel().setText(
                        "Error: No se pudo abrir COM3"
                    )
                );
                return;
            }
            
            System.out.println("✓ Puerto COM3 abierto");
            
            Platform.runLater(() -> 
                app.getVentanaAcercar().getStatusLabel().setText(
                    "Esperando Arduino (5 seg)..."
                )
            );
            
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            System.out.println("✓ Listo para leer");
            
            Platform.runLater(() -> 
                app.getVentanaAcercar().getStatusLabel().setText(
                    "Acerca UNA tarjeta RFID..."
                )
            );
            
            // Leer SOLO UNA TARJETA
            try {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(arduino.getInputStream())
                );
                
                boolean tarjetaLeida = false;
                
                while (running && !tarjetaLeida) {
                    
                    if (arduino.bytesAvailable() > 0) {
                        String linea = reader.readLine();
                        
                        if (linea != null) {
                            String rfidCode = linea.trim();
                            
                            System.out.println("Dato recibido: [" + rfidCode + "]");
                            
                            if (!rfidCode.isEmpty() && rfidCode.matches("[0-9A-Fa-f]+")) {
                                System.out.println(">>> RFID LEÍDO: " + rfidCode);
                                
                                String codigoFinal = rfidCode.toUpperCase();
                                
                                Platform.runLater(() -> {

                                    app.getVentanaAcercar().getStatusLabel()
                                        .setText("✓ Tarjeta leída: " + codigoFinal);
                                    app.getVentanaAcercar().setCodigo(codigoFinal);
                                });
                                                                
                                tarjetaLeida = true;
                                System.out.println("Lectura completada. Cerrando conexión...");
                                Thread.sleep(2000);
                                
                              
                            }
                        }
                    } else {
                        Thread.sleep(50);
                    }
                }
                
                reader.close();
                
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                e.printStackTrace();
            } finally {
                detener(stage, app);
            }
        });
        
        serialThread.setDaemon(true);
        serialThread.start();
    }
    ArrayList<String> codigos= new ArrayList<>();
    
    public void detener(Stage stage, App app) {
        running = false;

        if (arduino != null && arduino.isOpen()) {
            arduino.closePort();
            System.out.println("✓ Puerto COM3 cerrado");
        }

        if (serialThread != null) {
            serialThread.interrupt();
        }

        Platform.runLater(() -> {
            Scene escena = app.getVentanaIngresar()
                              .EscenaIngresar(stage, app);
            stage.setScene(escena);
            stage.setMaximized(true);
        });
    }
    
    
    public void iniciarLecturaSerial2(Stage stage, App app, Consumer<ArrayList<String>> onCodigosLeidos) {

        running = true;
        codigos.clear();

        serialThread = new Thread(() -> {

            arduino = SerialPort.getCommPort("COM3");
            arduino.setComPortParameters(9600, 8, 1, SerialPort.NO_PARITY);
            arduino.setComPortTimeouts(
                    SerialPort.TIMEOUT_READ_BLOCKING,
                    1000,
                    0
            );

            if (!arduino.openPort()) {
                Platform.runLater(() ->
                    app.getVentanaAcercar().getStatusLabel()
                       .setText("Error: No se pudo abrir COM3")
                );
                return;
            }

            try {
                Thread.sleep(2000);

                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(arduino.getInputStream())
                );

                long tiempoInicio = System.currentTimeMillis();
                long duracion = 10_000; // 10 segundos

                while (running && (System.currentTimeMillis() - tiempoInicio) < duracion) {

                    if (arduino.bytesAvailable() > 0) {

                        String linea = reader.readLine();

                        if (linea != null && linea.matches("[0-9A-Fa-f]+")) {

                            String codigoFinal = linea.trim().toUpperCase();

                            if (!codigos.contains(codigoFinal)) {
                                codigos.add(codigoFinal);

                                Platform.runLater(() ->
                                    app.getVentanaAcercar().getStatusLabel()
                                       .setText("✓ Código leído: " + codigoFinal)
                                );
                            }
                        }
                    }
                }

                reader.close();

                // PASAR TODOS LOS CÓDIGOS DESPUÉS DE 10 SEGUNDOS
                Platform.runLater(() -> onCodigosLeidos.accept(codigos));

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                detener2(stage, app);
            }
        });

        serialThread.setDaemon(true);
        serialThread.start();
    }

    
    public void detener2(Stage stage, App app) {
        running = false;

        if (arduino != null && arduino.isOpen()) {
            arduino.closePort();
            System.out.println("✓ Puerto COM3 cerrado");
        }

        if (serialThread != null) {
            serialThread.interrupt();
        }

    }
    
}