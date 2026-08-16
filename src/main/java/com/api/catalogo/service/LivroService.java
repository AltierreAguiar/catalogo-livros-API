package com.api.catalogo.service;

import com.api.catalogo.entities.Livro;
import com.api.catalogo.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;



@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public List<Livro> findAll(){
        return livroRepository.findAll();
    }

    public Optional<Livro> findById(Long Id){
        return livroRepository.findById(Id);
    }

    public Livro salvar(Livro livro){
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        return livroRepository.findById(id)
                .map(livro -> {
                    livro.setTitulo(livroAtualizado.getTitulo());
                    livro.setAutor(livroAtualizado.getAutor());
                    livro.setCategoria(livroAtualizado.getCategoria());
                    livro.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
                    livro.setIsbn(livroAtualizado.getIsbn());
                    return livroRepository.save(livro);
                })
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com id: " + id));
    }

    public void deletar(Long id){
        livroRepository.deleteById(id);
    }

    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }

    public List<Livro> buscarPorAutor(String autor){
        return livroRepository.findByAutorContainingIgnoreCase(autor);
    }
}
