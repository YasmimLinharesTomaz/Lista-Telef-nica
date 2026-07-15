package modelo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;//ordenações especificas
import java.util.List;



public class Agenda {
    List<Contato> contatos = new ArrayList<>();
    public void adicionar(Contato c){
        contatos.add(c);//add é usado para adicionar elementos ao final da lista 

    }
    public boolean remover(String nome){
        for (Contato c : contatos) {
            if(c.getNome().equalsIgnoreCase(nome)){
                contatos.remove(c);
                return true;
            }
        }
        return false;
    }
    //for each
    public Contato buscarPorNome(String nome){
        for (Contato c: contatos){
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public List<Contato> listarTodos(){
        return contatos;
    }

    public void ordenar(){
        contatos.sort(Comparator.comparing(c -> c.getNome().toLowerCase()));
    }

    public boolean editar(String nome, String novoTelefone, String novoEmail){
        Contato c = buscarPorNome(nome);
        if (c == null) return false;
        if (novoTelefone != null && !novoTelefone.isBlank()) c.setTelefone(novoTelefone);
        if (novoEmail != null && !novoEmail.isBlank()) c.setEmail(novoEmail);
        return true;
            
        }

        public List<Contato> buscaParcial(String termo){
            List<Contato> resultado = new ArrayList<>();//lista vazia
            String termoLower = termo.toLowerCase();
            for (Contato c : contatos){ //percorre os contatos
                if (c.getNome().toLowerCase().contains(termoLower) || c.getTelefone().contains(termoLower)) {
                    resultado.add(c);
                }
            }
            return resultado;
        }

        private final String arquivo = "contatos.txt";

        public void salvar(){

            try (PrintWriter pp = new PrintWriter(new FileWriter(arquivo))){
                for (Contato c : contatos){
                    pp.println(c.getNome() + ";" + c.getTelefone() + ";" + c.getEmail());
                }
            } catch (Exception e) {
                System.out.println("Erro ao salvar:" + e.getMessage());
            }
        }
          //espelho do salvar
          public void carregar(){
            File f = new File(arquivo);//ponte de verificação
            if (!f.exists()) return;
            try (BufferedReader bah = new BufferedReader(new FileReader(f))){
                String linha;
                while ((linha = bah.readLine()) != null) {
                    String[] partes = linha.split(";", -1);
                    contatos.add(new Contato(partes [0], partes[1], partes[2]));
                    
                }
            } catch (Exception e) {
                System.out.println("Erro ao carregar: " + e.getMessage());
            }
          }

    }





//void significa que nao devolve nada