package kernel.fabrica;
import kernel.productos.*;
import kernel.productos.enano.*;
public class FabricaEnano implements FabricaPersonaje {
    public Cuerpo crearCuerpo() { return new CuerpoEnano(); }
    public Arma crearArma() { return new MartilloEnano(); }
    public Escudo crearEscudo() { return new EscudoEnano(); }
    public Montura crearMontura() { return new Carnero(); }
}