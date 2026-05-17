import java.util.*;

public class GestorMemoria {

    List<BloqueMemoria> memoria = new ArrayList<>();

    List<BloqueMemoria> memoriaOriginal = new ArrayList<>();

    int contador = 1;

    public GestorMemoria() {
        Random r = new Random();

        for (int i = 1; i <= 6; i++) {
            memoria.add(new BloqueMemoria(i, (r.nextInt(10) + 5) * 4));
        }

        guardarCopia();
    }

    public void guardarCopia() {
        memoriaOriginal.clear();

        for (BloqueMemoria b : memoria) {
            memoriaOriginal.add(b.copiar());
        }
    }

    public boolean asignar(int tamaño) {

        for (int i = 0; i < memoria.size(); i++) {
            BloqueMemoria b = memoria.get(i);

            if (b.libre && b.tamaño >= tamaño) {

                BloqueMemoria nuevo = new BloqueMemoria(b.id, tamaño);
                nuevo.libre = false;
                nuevo.proceso = "P" + contador++;

                b.tamaño -= tamaño;

                memoria.add(i, nuevo);

                if (b.tamaño == 0) {
                    memoria.remove(i + 1);
                }

                return true;
            }
        }
        return false;
    }

    public void liberar(String proceso) {
        for (BloqueMemoria b : memoria) {
            if (!b.libre && b.proceso.equals(proceso)) {
                b.libre = true;
                b.proceso = "";
            }
        }
    }

    public void compactar() {

        guardarCopia();

        List<BloqueMemoria> nueva = new ArrayList<>();
        int libre = 0;

        for (BloqueMemoria b : memoria) {
            if (!b.libre) {
                nueva.add(b);
            } else {
                libre += b.tamaño;
            }
        }

        if (libre > 0) {
            nueva.add(new BloqueMemoria(99, libre));
        }

        memoria = nueva;
    }

    public void descompactar() {

        memoria.clear();

        for (BloqueMemoria b : memoriaOriginal) {
            memoria.add(b.copiar());
        }
    }

    public int libre() {
        return memoria.stream()
                .filter(b -> b.libre)
                .mapToInt(b -> b.tamaño)
                .sum();
    }

    public int usada() {
        return memoria.stream()
                .filter(b -> !b.libre)
                .mapToInt(b -> b.tamaño)
                .sum();
    }
}