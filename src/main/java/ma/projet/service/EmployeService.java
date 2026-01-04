package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployeService extends BaseService<Employe> {
    public EmployeService() {
        super(Employe.class);
    }

    public List<Tache> tachesRealiseesParEmploye(Employe employe) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select et.tache from EmployeTache et where et.employe = :emp",
                            Tache.class)
                    .setParameter("emp", employe)
                    .getResultList();
        }
    }

    public List<Projet> projetsGeresParEmploye(Employe employe) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select p from Projet p where p.chefProjet = :emp",
                            Projet.class)
                    .setParameter("emp", employe)
                    .getResultList();
        }
    }
}
