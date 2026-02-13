package sn.gestionlivres.repository.implement;

import jakarta.persistence.EntityManager;
import sn.gestionlivres.entity.Livre;
import sn.gestionlivres.repository.ILivre;
import sn.gestionlivres.utils.JpaUtil;
import java.util.List;
import jakarta.persistence.EntityManager;


public class LivreRepository implements ILivre {

    private EntityManager entityManager;

    public LivreRepository() {

        this.entityManager = JpaUtil.getEntityManagerFactory().createEntityManager();
    }

    @Override
    public List<Livre> getLivre() {
        List<Livre> mesLivres;
        this.entityManager.getTransaction().begin();
        mesLivres = this.entityManager.createQuery("FROM Livre", Livre.class).getResultList();
        this.entityManager.getTransaction().commit();
        return mesLivres;
    }

    @Override
    public void saveLivre(Livre livre) {
        this.entityManager.getTransaction().begin();
        this.entityManager.persist(livre);
        this.entityManager.getTransaction().commit();
    }

    @Override
    public void deleteLivre(Long id) {
        this.entityManager.getTransaction().begin();
        Livre livre = this.findByIDLivre(id);
        if (livre != null) {
            this.entityManager.remove(livre);
        }
        this.entityManager.getTransaction().commit();
    }

    @Override
    public Livre findByIDLivre(Long id) {
        return this.entityManager.find(Livre.class, id);
    }

    @Override
    public void updateLivre(Livre livre) {
        this.entityManager.getTransaction().begin();
        this.entityManager.merge(livre);
        this.entityManager.getTransaction().commit();
    }
}
