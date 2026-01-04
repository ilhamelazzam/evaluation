package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProjetService extends BaseService<Projet> {
    public ProjetService() {
        super(Projet.class);
    }

    public List<Tache> tachesPlanifiees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select t from Tache t where t.projet.id = :pid",
                            Tache.class)
                    .setParameter("pid", projetId)
                    .getResultList();
        }
    }

    public List<Tache> tachesRealiseesAvecDates(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select distinct et.tache from EmployeTache et " +
                                    "where et.tache.projet.id = :pid",
                            Tache.class)
                    .setParameter("pid", projetId)
                    .getResultList();
        }
    }
}
