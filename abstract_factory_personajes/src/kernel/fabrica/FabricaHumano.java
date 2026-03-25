package kernel.fabrica;
import kernel.productos.*;
import kernel.productos.humano.*;
public class FabricaHumano implements FabricaPersonaje {
    public Cuerpo crearCuerpo() { return new CuerpoHumano(); }
    public Arma crearArma() { return new EspadaHumano(); }
    public Escudo crearEscudo() { return new EscudoHumano(); }
    public Montura crearMontura() { return new Caballo(); }
}