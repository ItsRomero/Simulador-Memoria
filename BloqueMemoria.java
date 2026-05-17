public class BloqueMemoria {
    int id;
    int tamaño;
    boolean libre;
    String proceso;

    public BloqueMemoria(int id, int tamaño) {
        this.id = id;
        this.tamaño = tamaño;
        this.libre = true;
        this.proceso = "";
    }

    public BloqueMemoria copiar() {
        BloqueMemoria copia = new BloqueMemoria(this.id, this.tamaño);
        copia.libre = this.libre;
        copia.proceso = this.proceso;
        return copia;
    }

    @Override
    public String toString() {
        return libre
                ? "[ID " + id + " | " + tamaño + "KB Libre]"
                : "[ID " + id + " | " + tamaño + "KB P: " + proceso + "]";
    }
}