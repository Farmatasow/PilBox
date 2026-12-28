package utils;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.*;

import pillBox.Medication;

import java.awt.*;
import java.time.DayOfWeek;

public class PrintPillBox {
    private String[] jours = {
            DayOfWeek.MONDAY.toString(),
            DayOfWeek.TUESDAY.toString(),
            DayOfWeek.WEDNESDAY.toString(),
            DayOfWeek.THURSDAY.toString(),
            DayOfWeek.FRIDAY.toString(),
            DayOfWeek.SATURDAY.toString(),
            DayOfWeek.SUNDAY.toString()
    };
    private String[] medicaments;
    private List<Medication> medications = new ArrayList<>();

    public PrintPillBox(String[] medicaments, List<Medication> medications) {
        this.afficher(jours, medicaments, medications);
    }

    public void afficher(String[] jours, String[] medicaments, List<Medication> medications) {

        JFrame fenetre = new JFrame("PillBox+-");
        fenetre.setSize(1000, 350);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(null);

        JPanel principal = new JPanel(new BorderLayout(15, 20));
        principal.setBackground(new Color(240, 245, 255));
        principal.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Titre
        JLabel titre = new JLabel(
                "MON PILULIER HEBDOMADAIRE",
                SwingConstants.CENTER);

        titre.setFont(new Font("Arial", Font.BOLD, 25));
        titre.setForeground(new Color(30, 70, 150));

        // Données du tableau
        String[][] donnees = new String[1][jours.length];

        for (int i = 0; i < jours.length; i++) {
            donnees[0][i] = medicaments[i];
        }

        // Création du tableau
        JTable tableau = new JTable(donnees, jours);

        tableau.setRowHeight(100);
        tableau.setFont(new Font("Arial", Font.BOLD, 15));
        tableau.setEnabled(false);

        // Style des en-têtes
        JTableHeader entete = tableau.getTableHeader();

        entete.setFont(new Font("Arial", Font.BOLD, 15));
        entete.setBackground(new Color(35, 90, 170));
        entete.setForeground(Color.WHITE);
        entete.setPreferredSize(new Dimension(100, 50));

        // Centrage des médicaments
        DefaultTableCellRenderer centre = new DefaultTableCellRenderer();

        centre.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < tableau.getColumnCount(); i++) {
            tableau.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centre);
        }

        JScrollPane scroll = new JScrollPane(tableau);

        principal.add(titre, BorderLayout.NORTH);
        principal.add(scroll, BorderLayout.CENTER);

        // Titre des notices
        JLabel titreNotices = new JLabel("NOTICES DES MÉDICAMENTS:");
        titreNotices.setFont(new Font("Arial", Font.BOLD, 22));

        principal.add(titreNotices);

        // Parcourir les médicaments
        for (Medication med : medications) {

            JPanel noticePanel = new JPanel();
            noticePanel.setLayout(new BoxLayout(noticePanel, BoxLayout.Y_AXIS));

            // Récupération des informations
            JLabel nom = new JLabel("Médicament : " + med.getPrescribedDose());

            // Ajouter ici les autres informations disponibles
            noticePanel.add(nom);

            principal.add(noticePanel);
        }
        fenetre.add(principal);

        fenetre.setVisible(true);
        //
        // Titre des notices
       
        //
    }
}