package transporte;

public class transporte {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		carro car=new carro();
		car.color="rojo";
		car.puertas=4;
		car.tipo="Toyota";
		car.Encender(true);
		car.Acelerar();
		car.velocidad=180;
		car.Detener(true);
		car.Apagar(false);
		car.MostrarCarro();

	}

}
