public class Pokemon {
	public int Id;
	public String Nombre;
	public String[] Tipos;
	public double PuntosVida;
	public String Entrenador;

public void ConsumirVida(int CantidadVidaConsumida) {
        this.PuntosVida -= CantidadVidaConsumida;
	if (PuntosVida < 0)
	    PuntosVida = 0;    
}

public void recargarVida(int CantidadVidaRecargada) {
        this.PuntosVida += CantidadVidaRecargada;
}

public double ObtenerVida() {
        return this.PuntosVida;
}

public String[] ObtenerTipos() {
        return this.Tipos;
}
}