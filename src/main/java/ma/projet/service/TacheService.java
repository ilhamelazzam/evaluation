package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class TacheService extends BaseService<Tache> {
    public TacheService() {
        super(Tache.class);
    }

    public List<Tache> tachesCheres() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Tache.expensive", Tache.class).getResultList();
        }
    }

    public List<Tache> tachesRealiseesEntre(LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select distinct et.tache from EmployeTache et " +
                                    "where et.dateDebutReelle >= :start and et.dateFinReelle <= :end",
                            Tache.class)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .getResultList();
        }
    }
}
