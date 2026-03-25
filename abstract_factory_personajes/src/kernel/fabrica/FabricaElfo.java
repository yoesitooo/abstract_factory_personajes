package kernel.fabrica;
import kernel.productos.*;
import kernel.productos.elfo.*;
public class FabricaElfo implements FabricaPersonaje {
    public Cuerpo crearCuerpo() { return new CuerpoElfo(); }
    public Arma crearArma() { return new ArcoElfo(); }
    public Escudo crearEscudo() { return new EscudoElfo(); }
    public Montura crearMontura() { return new Ciervo(); }
}