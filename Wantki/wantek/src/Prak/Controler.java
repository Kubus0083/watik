package Prak;

import javax.swing.*;


public class Controler {


      Model  model;
      View view;


    public Controler(Model model, View view) {
        this.model = model;
        this.view = view;
        initController();
    }


    private void initController() {
        if (model.walidujBaze()!=true){
            view.ustawStatus("błąd połączenia z bazą");
            view.getZalogujButton().setEnabled(false);
        }


        view.getZalogujButton().addActionListener(e -> rozpocznijLogowanie());

    }


    private void rozpocznijLogowanie() {

        String login = view.getLogin();
        String haslo = view.getHaslo();


        if (login.isBlank() || haslo.isBlank()) {
            view.ustawStatus("Uzupełnij login i hasło!");
            return;
        }


        view.getZalogujButton().setEnabled(false);
        view.ustawStatus("Trwa weryfikacja danych...");


        new SwingWorker<Boolean, Void>() {


            @Override
            protected Boolean doInBackground() {
                return model.walidujLogowanie(login, haslo);
            }


            @Override
            protected void done() {
                try {
                    boolean wynik = get();
                    if (wynik) {
                        view.ustawStatus("Logowanie pomyślne!");
                    }

                    else {
                        view.ustawStatus("Błędny login lub hasło!");
                    }
                } catch (Exception e) {
                    view.ustawStatus("Błąd: " + e.getMessage());
                } finally {
                    view.getZalogujButton().setEnabled(true);
                }
            }


        }.execute();
    }
}
