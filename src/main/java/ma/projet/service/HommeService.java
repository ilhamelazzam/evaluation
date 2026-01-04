package ma.projet.service;

import ma.projet.classes.Homme;
import ma.projet.classes.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class HommeService extends BaseService<Homme> {
    public HommeService() {
        super(Homme.class);
    }

    public List<Mariage> epousesEntre(Homme homme, LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select m from Mariage m where m.homme = :h and m.dateDebut between :start and :end",
                            Mariage.class)
                    .setParameter("h", homme)
                    .setParameter("start", start)
                    .setParameter("end", end)
                    .getResultList();
        }
    }

    public List<Mariage> mariagesAvecDetails(Homme homme) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select m from Mariage m join fetch m.femme where m.homme = :h",
                            Mariage.class)
                    .setParameter("h", homme)
                    .getResultList();
        }
    }
}
