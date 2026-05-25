package br.com.dsouza.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import br.com.dsouza.domain.Produto;

public class ProdutoDAO implements IProdutoDAO {

    private EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("ExercicioMod32");

    @Override
    public void cadastrar(Produto produto) {

        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        em.persist(produto);

        em.getTransaction().commit();

        em.close();
    }
}