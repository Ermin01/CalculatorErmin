import javax.swing.*;
import java.awt.event.KeyEvent;

public class CalulatorHam {
    private JPanel mainPanel;
    private JButton btnsedam;
    private JButton btnosam;
    private JButton btndevet;
    private JButton btncetri;
    private JButton btnpet;
    private JButton btnseset;
    private JButton btnjedan;
    private JButton btndva;
    private JButton btntri;
    private JButton btnzarez;
    private JButton btnnula;
    private JButton MNOZENJE;
    private JButton DIJELI;
    private JButton MINUS;
    private JButton PLUS;
    private JButton Sabrano;
    private JButton BRISIZAJEDAN;
    private JButton CLEAR;
    private JButton CEButton;
    private JButton procenat;
    private JTextField Rezultati;
    private JButton kvadratnikorijen;
    private JButton reciprocnavrijednost;

    private double prviBroj = 0;
    private double drugiBroj = 0;
    private String operacija = "";
    private boolean novaOperacija = true;




    public CalulatorHam() {








        Rezultati.setEditable(true);

        Rezultati.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                e.consume();
            }

            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                int key = e.getKeyCode();
                char ch = e.getKeyChar();

                if ((key >= KeyEvent.VK_0 && key <= KeyEvent.VK_9) ||
                        (key >= KeyEvent.VK_NUMPAD0 && key <= KeyEvent.VK_NUMPAD9)) {
                    dodajBroj(String.valueOf(ch));
                }

                if (key == KeyEvent.VK_ENTER) izracunaj();
                if (key == KeyEvent.VK_BACK_SPACE) obrisiZadnjiZnak();

                if (ch == '+' || key == KeyEvent.VK_ADD) postaviOperaciju("+");
                else if (ch == '-' || key == KeyEvent.VK_SUBTRACT) postaviOperaciju("-");
                else if (ch == '*' || key == KeyEvent.VK_MULTIPLY) postaviOperaciju("*");
                else if (ch == '/' || key == KeyEvent.VK_DIVIDE) postaviOperaciju("/");

                if (ch == '.' || ch == ',') dodajTacku();
            }
        });

        btnjedan.addActionListener(e -> dodajBroj("1"));
        btndva.addActionListener(e -> dodajBroj("2"));
        btntri.addActionListener(e -> dodajBroj("3"));
        btncetri.addActionListener(e -> dodajBroj("4"));
        btnpet.addActionListener(e -> dodajBroj("5"));
        btnseset.addActionListener(e -> dodajBroj("6"));
        btnsedam.addActionListener(e -> dodajBroj("7"));
        btnosam.addActionListener(e -> dodajBroj("8"));
        btndevet.addActionListener(e -> dodajBroj("9"));
        btnnula.addActionListener(e -> dodajBroj("0"));
        btnzarez.addActionListener(e -> dodajTacku());
        kvadratnikorijen.addActionListener(e -> korijen());
        procenat.addActionListener(e -> izracunajProcenat());
        CEButton.addActionListener(e -> CEButton.setText(""));
        PLUS.addActionListener(e -> postaviOperaciju("+"));
        MINUS.addActionListener(e -> postaviOperaciju("-"));
        MNOZENJE.addActionListener(e -> postaviOperaciju("*"));
        DIJELI.addActionListener(e -> postaviOperaciju("/"));

        Sabrano.addActionListener(e -> izracunaj());
        CLEAR.addActionListener(e -> Rezultati.setText(""));
        BRISIZAJEDAN.addActionListener(e -> obrisiZadnjiZnak());
    }

    private void dodajBroj(String broj) {
        if (novaOperacija) {
            Rezultati.setText(broj);
            novaOperacija = false;
        } else {
            Rezultati.setText(Rezultati.getText() + broj);
        }
    }

    private void dodajTacku() {
        String tekst = Rezultati.getText();
        if (!tekst.contains(".")) {
            Rezultati.setText(tekst + ".");
            novaOperacija = false;
        }
    }

    private void postaviOperaciju(String op) {
        try {
            prviBroj = Double.parseDouble(Rezultati.getText());
            operacija = op;
            novaOperacija = true;
        } catch (Exception e) {
            Rezultati.setText("Greška");
        }
    }

    private void izracunaj() {
        try {
            drugiBroj = Double.parseDouble(Rezultati.getText());
            double rezultat = 0;

            switch (operacija) {
                case "+" -> rezultat = prviBroj + drugiBroj;
                case "-" -> rezultat = prviBroj - drugiBroj;
                case "*" -> rezultat = prviBroj * drugiBroj;
                case "/" -> rezultat = drugiBroj != 0 ? prviBroj / drugiBroj : 0;
                default -> Rezultati.setText("Greška");
            }

            Rezultati.setText(String.valueOf(rezultat));
            prviBroj = rezultat;
            novaOperacija = true;
        } catch (Exception e) {
            Rezultati.setText("Greška");
        }
    }

    private void obrisiZadnjiZnak() {
        String tekst = Rezultati.getText();
        if (tekst.length() > 0) {
            Rezultati.setText(tekst.substring(0, tekst.length() - 1));
        }
    }


//    dodaci neki

    private void korijen() {
        try {
            double broj = Double.parseDouble(Rezultati.getText());
            if (broj < 0) {
                Rezultati.setText("Greška");
            } else {
                double rezultat = Math.sqrt(broj);
                Rezultati.setText(String.valueOf(rezultat));
                novaOperacija = true;
            }
        } catch (Exception e) {
            Rezultati.setText("Greška");
        }
    }

    private void izracunajProcenat() {
        try {
            double broj = Double.parseDouble(Rezultati.getText());
            double rezultat = 0;

            switch (operacija) {
                case "+" -> rezultat = prviBroj + (prviBroj * broj / 100);
                case "-" -> rezultat = prviBroj - (prviBroj * broj / 100);
                case "*" -> rezultat = prviBroj * (broj / 100);
                case "/" -> {
                    if (broj == 0) {
                        Rezultati.setText("Greška");
                        return;
                    }
                    rezultat = prviBroj / (broj / 100);
                }
                default -> rezultat = broj / 100; // ako nema operacije, samo prikaži procenat samog broja
            }

            Rezultati.setText(String.valueOf(rezultat));
            prviBroj = rezultat;
            novaOperacija = true;
        } catch (Exception e) {
            Rezultati.setText("Greška");
        }
    }



    public JPanel getMainPanel() {
        return mainPanel;
    }


}
