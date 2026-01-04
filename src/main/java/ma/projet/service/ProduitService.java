package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class ProduitService extends BaseService<Produit> {
    public ProduitService() {
        super(Produit.class);
    }

    public List<Produit> findByCategorie(Categorie categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select p from Produit p where p.categorie = :cat", Produit.class)
                    .setParameter("cat", categorie)
                    .getResultList();
        }
    }

    public List<Produit> findOrderedBetween(LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select distinct l.produit from LigneCommandeProduit l " +
                                    "where l.commande.date between :start and :end",
                            Produit.class)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .getResultList();
        }
    }

    public List<Produit> findByCommande(Commande commande) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select l.produit from LigneCommandeProduit l where l.commande = :cmd",
                            Produit.class)
                    .setParameter("cmd", commande)
                    .getResultList();
        }
    }

    public List<Produit> findExpensive() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Produit.expensive", Produit.class).getResultList();
        }
    }
}
