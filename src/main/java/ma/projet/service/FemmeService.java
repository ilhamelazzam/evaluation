package ma.projet.service;

import ma.projet.classes.Femme;
import ma.projet.classes.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class FemmeService extends BaseService<Femme> {
    public FemmeService() {
        super(Femme.class);
    }

    public long nombreEnfantsEntre(Femme femme, LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> q = session.createNativeQuery(
                            "select coalesce(sum(m.nbrEnfant),0) from Mariage m " +
                                    "where m.femme_id = :fid and m.dateDebut between :start and :end",
                            Long.class)
                    .setParameter("fid", femme.getId())
                    .setParameter("start", start)
                    .setParameter("end", end);
            Long res = q.uniqueResult();
            return res == null ? 0 : res;
        }
    }

    public List<Femme> femmesMarieesDeuxFoisOuPlus() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createNamedQuery("Femme.marriedTwice", Femme.class).getResultList();
        }
    }
}
