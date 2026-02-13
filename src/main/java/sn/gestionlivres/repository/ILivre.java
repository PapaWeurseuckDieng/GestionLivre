package sn.gestionlivres.repository;

import sn.gestionlivres.entity.Livre;

import java.util.List;

public interface ILivre {

    public List<Livre> getLivre();

    public void saveLivre(Livre livre);

    public void updateLivre(Livre livre);

    public void deleteLivre(Long id);

    public Livre findByIDLivre(Long id);

}
