package sn.gestionlivres.repository;

import sn.gestionlivres.entity.TypeLivre;

import java.util.List;

public interface ITypeLivre {

    public List<TypeLivre> getTypeLivre();

    public void saveTypeLivre(TypeLivre livre);

    public void updateTypeLivre(TypeLivre livre);

    public void deleteTypeLivre(Long id);

    public TypeLivre findByIDTypeLivre(Long id);

}
