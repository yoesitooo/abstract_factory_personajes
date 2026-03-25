package kernel.fabrica;
import kernel.productos.*;
import kernel.productos.orco.*;
public class FabricaOrco implements FabricaPersonaje {
    public Cuerpo crearCuerpo() { return new CuerpoOrco(); }
    public Arma crearArma() { return new HachaOrco(); }
    public Escudo crearEscudo() { return new EscudoOrco(); }
    public Montura crearMontura() { return new Lobo(); }
}