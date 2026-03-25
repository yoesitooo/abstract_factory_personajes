package kernel.fabrica;
import kernel.productos.*;
public interface FabricaPersonaje {
    Cuerpo crearCuerpo();
    Arma crearArma();
    Escudo crearEscudo();
    Montura crearMontura();
}