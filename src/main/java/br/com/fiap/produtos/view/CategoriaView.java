package br.com.fiap.produtos.view;

import br.com.fiap.produtos.model.Categoria;
import br.com.fiap.produtos.repository.CategoriaCollectionRepository;

import javax.swing.*;

public class CategoriaView {


           static CategoriaCollectionRepository repository;

        public static Categoria select(Categoria categoria) {

            Categoria ret = (Categoria) JOptionPane.showInputDialog(
                    null, // componente pai. Como não temos será null
                    "Selecione uma categoria",
                    "Menu",
                    JOptionPane.QUESTION_MESSAGE,
                    null, // icone
                    repository.findAll().toArray(), // Número da opção
                    categoria == null ? 1 : categoria);
            return ret;
        }
        public void sucesso(Categoria categoria){
            JOptionPane.showMessageDialog(null, "Categoria Salva com Sucesso");
        }

    public void suceco(Categoria categoria){
        JOptionPane.showMessageDialog(null, "Categoria "+ categoria.getNome()+ "foi Salva com Sucesso");

    }

    public static Categoria form(){
        String nome = JOptionPane.showInputDialog(null, "Informe o nome da Categoria");

        return new Categoria(nome);
         }
    }
