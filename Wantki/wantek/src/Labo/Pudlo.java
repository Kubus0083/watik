
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Pudlo extends JFrame {
    public Pudlo(){
        super("labo");
        JButton btn = new JButton("Start");
        JLabel lbl = new JLabel("Status");

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SwingWorker<String, Void>() {
                    @Override
                    protected String doInBackground() throws Exception {
                        for (int i = 0; i < 5; i++) {
                            try {
                                Thread.sleep(1000); // 5 sekund blokady
                            } catch (InterruptedException ex) {
                                throw new RuntimeException(ex);
                            }
                            publish(i);
                        }

                        return "";
                    }

                    private void publish(int i) {
                        process(i);
                    }

                    protected void process(int i) {
                        lbl.setText("Pracuję... " + (i + 1) + "s");
                        btn.setEnabled(false);
                    }

                    @Override

                    protected void done() {
                        lbl.setText("Zakończono blokadę.");
                        btn.setEnabled(false);
                    }
                }.execute();
            }
        });
        setLayout(new FlowLayout());
        add(btn);
        add(lbl);
        setVisible(true);
        setSize(new Dimension(500,500));
    }


}

void main() {
    new Pudlo();
}

