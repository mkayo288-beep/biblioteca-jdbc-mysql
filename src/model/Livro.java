package model;

/**
 * Classe que representa a entidade Livro.
 */
public class Livro {
    
    private int idLivro;
    private String titulo;
    private String isbn;
    private int anoPublicacao;
    private int quantidadeTotal;
    private int quantidadeDisponivel;
    private int idCategoria;
    private int idAutor;
    
    // Construtores
    public Livro() {
    }
    
    public Livro(String titulo, String isbn, int anoPublicacao, int quantidadeTotal, 
                 int quantidadeDisponivel, int idCategoria, int idAutor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.idCategoria = idCategoria;
        this.idAutor = idAutor;
    }
    
    public Livro(int idLivro, String titulo, String isbn, int anoPublicacao, 
                 int quantidadeTotal, int quantidadeDisponivel, int idCategoria, int idAutor) {
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.idCategoria = idCategoria;
        this.idAutor = idAutor;
    }
    
    // Getters e Setters
    public int getIdLivro() {
        return idLivro;
    }
    
    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public int getAnoPublicacao() {
        return anoPublicacao;
    }
    
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
    
    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }
    
    public void setQuantidadeTotal(int quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal;
    }
    
    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }
    
    public void setQuantidadeDisponivel(int quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }
    
    public int getIdCategoria() {
        return idCategoria;
    }
    
    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }
    
    public int getIdAutor() {
        return idAutor;
    }
    
    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }
    
    @Override
    public String toString() {
        return "Livro{" +
                "idLivro=" + idLivro +
                ", titulo='" + titulo + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", quantidadeTotal=" + quantidadeTotal +
                ", quantidadeDisponivel=" + quantidadeDisponivel +
                ", idCategoria=" + idCategoria +
                ", idAutor=" + idAutor +
                '}';
    }
}
