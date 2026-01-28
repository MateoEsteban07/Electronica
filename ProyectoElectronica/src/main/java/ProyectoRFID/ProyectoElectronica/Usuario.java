package ProyectoRFID.ProyectoElectronica;

public class Usuario {
 String codigo, nombre;

 public String getCodigo() {
	return codigo;
 }

 public void setCodigo(String codigo) {
	this.codigo = codigo;
 }

 public String getNombre() {
	return nombre;
 }

 public void setNombre(String nombre) {
	this.nombre = nombre;
 }

 public Usuario(String codigo, String nombre) {
	super();
	this.codigo = codigo;
	this.nombre = nombre;
 }

 public Usuario() {
	super();
 }
 
}
