package tn.univ.ui;

import tn.univ.dao.Database;
import tn.univ.dao.ObjetDAO;
import tn.univ.model.Objet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FindItCampusUI extends JFrame {

    private final ObjetDAO dao = new ObjetDAO();

    private final JTextField nomField = new JTextField();
    private final JTextField categorieField = new JTextField();
    private final JTextField lieuField = new JTextField();
    private final JTextField dateField = new JTextField("2026-12-04");
    private final JComboBox<String> statutBox =
            new JComboBox<>(new String[]{"PERDU", "TROUVE"});
    private final JTextField descriptionField = new JTextField();

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Nom", "Catégorie", "Lieu", "Date", "Statut", "Description"},
            0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(tableModel);

    public FindItCampusUI() {
        setTitle("FindItCampus - Objets perdus et trouves");
        setSize(1000, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel titre = new JLabel("FindItCampus", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel formulaire = new JPanel(new GridLayout(0, 2, 8, 8));
        formulaire.setBorder(BorderFactory.createTitledBorder("Declarer un objet"));

        formulaire.add(new JLabel("Nom :"));
        formulaire.add(nomField);
        formulaire.add(new JLabel("Categorie :"));
        formulaire.add(categorieField);
        formulaire.add(new JLabel("Lieu :"));
        formulaire.add(lieuField);
        formulaire.add(new JLabel("Date (AAAA-MM-JJ) :"));
        formulaire.add(dateField);
        formulaire.add(new JLabel("Statut :"));
        formulaire.add(statutBox);
        formulaire.add(new JLabel("Description :"));
        formulaire.add(descriptionField);

        JButton ajouterButton = new JButton("Ajouter");
        JButton actualiserButton = new JButton("Actualiser la liste");
        JButton supprimerButton = new JButton("Supprimer l'objet selectionne");

        JPanel boutons = new JPanel(new FlowLayout());
        boutons.add(ajouterButton);
        boutons.add(actualiserButton);
        boutons.add(supprimerButton);

        JPanel haut = new JPanel(new BorderLayout(8, 8));
        haut.add(titre, BorderLayout.NORTH);
        haut.add(formulaire, BorderLayout.CENTER);
        haut.add(boutons, BorderLayout.SOUTH);

        add(haut, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        ajouterButton.addActionListener(e -> ajouterObjet());
        actualiserButton.addActionListener(e -> actualiserListe());
        supprimerButton.addActionListener(e -> supprimerObjet());

        Database.initialize();
        actualiserListe();
    }

    private void ajouterObjet() {
        String nom = nomField.getText().trim();
        String categorie = categorieField.getText().trim();
        String lieu = lieuField.getText().trim();
        String date = dateField.getText().trim();
        String statut = (String) statutBox.getSelectedItem();
        String description = descriptionField.getText().trim();

        if (nom.isEmpty() || categorie.isEmpty() || lieu.isEmpty() || date.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Remplissez le nom, la categorie, le lieu et la date.");
            return;
        }

        Objet objet = new Objet(0, nom, categorie, lieu, date, statut, description);

        if (dao.ajouter(objet)) {
            JOptionPane.showMessageDialog(this, "Objet ajoute avec succes !");
            nomField.setText("");
            categorieField.setText("");
            lieuField.setText("");
            descriptionField.setText("");
            actualiserListe();
        } else {
            JOptionPane.showMessageDialog(this, "Erreur lors de l'ajout.");
        }
    }

    private void actualiserListe() {
        tableModel.setRowCount(0);
        List<Objet> objets = dao.listerTous();

        for (Objet objet : objets) {
            tableModel.addRow(new Object[]{
                    objet.getId(),
                    objet.getNom(),
                    objet.getCategorie(),
                    objet.getLieu(),
                    objet.getDateDeclaration(),
                    objet.getStatut(),
                    objet.getDescription()
            });
        }
    }

    private void supprimerObjet() {
        int ligne = table.getSelectedRow();

        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Selectionnez un objet dans la liste.");
            return;
        }

        int id = (int) tableModel.getValueAt(ligne, 0);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous vraiment supprimer cet objet ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            if (dao.supprimer(id)) {
                JOptionPane.showMessageDialog(this, "Objet supprime.");
                actualiserListe();
            } else {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FindItCampusUI().setVisible(true));
    }
}
