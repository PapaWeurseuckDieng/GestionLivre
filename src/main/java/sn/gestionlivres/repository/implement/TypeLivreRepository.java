package sn.gestionlivres.repository.implement;


import jakarta.persistence.EntityManager;
import sn.gestionlivres.entity.TypeLivre;
import sn.gestionlivres.repository.ITypeLivre;
import sn.gestionlivres.utils.JpaUtil;
import java.util.List;
import jakarta.persistence.EntityManager;

public class TypeLivreRepository implements ITypeLivre {
    private EntityManager entityManager;

    public TypeLivreRepository() {
        this.entityManager = JpaUtil.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public List<TypeLivre> getTypeLivre() {
        List<TypeLivre> types;
        this.entityManager.getTransaction().begin();
        types = this.entityManager.createQuery("FROM TypeLivre", TypeLivre.class).getResultList();
        this.entityManager.getTransaction().commit();
        return types;
    }

    @Override
    public void saveTypeLivre(TypeLivre typeLivre) {
        this.entityManager.getTransaction().begin();
        this.entityManager.persist(typeLivre);
        this.entityManager.getTransaction().commit();
    }

    @Override
    public void deleteTypeLivre(Long id) {
        this.entityManager.getTransaction().begin();
        TypeLivre type = this.findByIDTypeLivre(id);
        if (type != null) {
            this.entityManager.remove(type);
        }
        this.entityManager.getTransaction().commit();
    }

    @Override
    public TypeLivre findByIDTypeLivre(Long id) {
        return this.entityManager.find(TypeLivre.class, id);
    }

    @Override
    public void updateTypeLivre(TypeLivre typeLivre) {
        this.entityManager.getTransaction().begin();
        this.entityManager.merge(typeLivre);
        this.entityManager.getTransaction().commit();
    }
}
