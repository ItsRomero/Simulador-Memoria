import javax.swing.*;
import java.awt.*;

public class FormMemoria extends JFrame {

    GestorMemoria g = new GestorMemoria();

    JTextField txt = new JTextField(5);
    JTextArea area = new JTextArea();
    JLabel lbl = new JLabel();

    public FormMemoria() {

        setTitle("Memoria First Fit PRO");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔵 PANEL SUPERIOR
        JPanel top = new JPanel();
        top.add(new JLabel("MB:"));
        top.add(txt);

        JButton add = new JButton("Agregar");
        JButton liberar = new JButton("Liberar");
        JButton compactar = new JButton("Compactar");
        JButton descompactar = new JButton("Descompactar");

        top.add(add);
        top.add(liberar);
        top.add(compactar);
        top.add(descompactar);

        add(top, BorderLayout.NORTH);

        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        add(lbl, BorderLayout.SOUTH);


        add.addActionListener(e -> {
            try {
                int t = Integer.parseInt(txt.getText());

                if (!g.asignar(t)) {
                    JOptionPane.showMessageDialog(this, "No hay espacio suficiente");
                }

                actualizar();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número válido");
            }
        });

        liberar.addActionListener(e -> {
            String p = JOptionPane.showInputDialog("Proceso a liberar (ej: P1):");

            if (p != null && !p.isEmpty()) {
                g.liberar(p);
                actualizar();
            }
        });

        compactar.addActionListener(e -> {
            g.compactar();
            actualizar();
        });

        descompactar.addActionListener(e -> {
            g.descompactar();
            actualizar();
        });

        actualizar();
        setVisible(true);
    }

    void actualizar() {

        area.setText("");

        for (BloqueMemoria b : g.memoria) {
            if (b.libre) {
                area.append("[LIBRE " + b.tamaño + "MB]\n");
            } else {
                area.append("[" + b.proceso + " " + b.tamaño + "MB]\n");
            }
        }

        lbl.setText(
                "Libre: " + g.libre() +
                "MB | Usada: " + g.usada() +
                "MB | Bloques: " + g.memoria.size()
        );
    }

    public static void main(String[] args) {
        new FormMemoria();
    }
}