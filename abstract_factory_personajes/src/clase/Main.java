package clase;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import kernel.fabrica.*;
import kernel.productos.*;

public class Main {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        FabricaPersonaje f = null;
        try {
            System.out.println("Seleccione una familia:");
            System.out.println("1. Humano");
            System.out.println("2. Orco");
            System.out.println("3. Elfo");
            System.out.println("4. Enano");

            int op = Integer.parseInt(br.readLine());

            if (op == 1) f = new FabricaHumano();
            else if (op == 2) f = new FabricaOrco();
            else if (op == 3) f = new FabricaElfo();
            else if (op == 4) f = new FabricaEnano();
            else { System.out.println("Opción inválida"); return; }

            Cuerpo c = f.crearCuerpo();
            Arma a = f.crearArma();
            Escudo e = f.crearEscudo();
            Montura m = f.crearMontura();

            System.out.println("\n--- PERSONAJE CREADO ---");
            c.mostrar();
            a.usar();
            e.defender();
            m.montar();

        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}