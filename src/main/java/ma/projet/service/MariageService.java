package ma.projet.service;

import ma.projet.classes.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.time.LocalDate;

public class MariageService extends BaseService<Mariage> {
    public MariageService() {
        super(Mariage.class);
    }

    public long hommesMarieesAQuatreEntre(LocalDate start, LocalDate end) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            var cb = session.getCriteriaBuilder();
            var cq = cb.createTupleQuery();
            var root = cq.from(Mariage.class);
            cq.multiselect(root.get("homme").get("id"), cb.count(root))
                    .where(cb.between(root.get("dateDebut"), start, end))
                    .groupBy(root.get("homme").get("id"))
                    .having(cb.ge(cb.count(root), 4));
            return session.createQuery(cq).getResultList().size();
        }
    }
}
