package com.aprendizagem.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import com.aprendizagem.adapter.out.persistence.mapper.ProdutoEntityMapper;
import com.aprendizagem.domain.model.Produto;
import com.aprendizagem.domain.port.out.ProdutoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ProdutoRepositoryImpl implements ProdutoRepository{
    
    private final EntityManager em;
    private final ProdutoEntityMapper mapper;

    public ProdutoRepositoryImpl(EntityManager em, ProdutoEntityMapper mapper){
        this.em = em;
        this.mapper = mapper;
    }

    @Override
    public Produto salvar(Produto produto){
        ProdutoEntity entity = mapper.toEntity(produto);
        if (entity.getId() == null){
            em.persist(entity);
        }else{
            entity = em.merge(entity);
        }
        return mapper.toDomain(entity);
    }

    @Override
    public List<Produto> listarTodos(){
       return em.createQuery("SELECT p FROM ProdutoEntity p", ProdutoEntity.class)
            .getResultList()
            .stream()
            .map(mapper::toDomain)
            .toList();
    }

    @Override
    public Optional<Produto> buscarPorId(Long id){
        ProdutoEntity entity = em.find(ProdutoEntity.class, id);
        return Optional.ofNullable(entity).map(mapper::toDomain);
    }

    @Override
    public void apagar(Long id){
        ProdutoEntity entity = em.find(ProdutoEntity.class, id);
        if (entity != null){
            em.remove(entity);
        }
    }

    @Override
    public boolean existePorId(Long id){
        return em.find(ProdutoEntity.class, id) != null;
    }
}
