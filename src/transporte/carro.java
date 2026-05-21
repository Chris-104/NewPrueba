package transporte;

public class carro {
double velocidad;
String color;
String tipo;
int puertas;
public void Acelerar() {
	if(velocidad<0) {
		System.out.println("El carro acelero hasta"+velocidad+"km/h");
		}else {
			System.out.println("El carro esta detenido");
		}
	
}
public void Detener (boolean Frenar) {
	if(Frenar==true && velocidad<0) {
		System.out.println("El carro se ha detenido");
	}else {
		System.out.println("El carro se esta moviendo");
	}
}
public void Encender (boolean encender) {
	if(encender!=true) {
		System.out.println("El carro se ha apagado");
	}else {
		System.out.println("El carro se ha encendido");
	}
	
}
public void Apagar (boolean apagar) {
	if(apagar!=true) {
		System.out.println("El carro se ha apagado");
		
	}else {
		System.out.println("El carro esta encendido");
	}
}
public void MostrarCarro() {
	System.out.println("El color del carro es"+color);
	System.out.println("El tipo de carro es"+tipo);
	System.out.println("Las puertas del carro son"+puertas);
}
}
