package micompilador;

/**
 *
 * @author mario
 */
public class MiCompilador {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Editor editor = new Editor();
                editor.setVisible(true);
            }
        });
    }
}