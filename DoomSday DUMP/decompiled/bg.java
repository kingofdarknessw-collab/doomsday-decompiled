import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.JTextField;

public final class bg
implements ActionListener {
    private JTextField a;

    public bg(JTextField jTextField) {
        this.a = jTextField;
    }

    public final void actionPerformed(ActionEvent serializable) {
        File file;
        serializable = new JFileChooser();
        ((JFileChooser)serializable).setFileSelectionMode(1);
        if (!this.a.getText().isEmpty() && (file = new File(this.a.getText()).getParentFile()) != null && file.exists()) {
            ((JFileChooser)serializable).setCurrentDirectory(file);
        }
        if (((JFileChooser)serializable).showOpenDialog(a.a) == 0) {
            this.a.setText(((JFileChooser)serializable).getSelectedFile().getAbsolutePath());
        }
    }
}
