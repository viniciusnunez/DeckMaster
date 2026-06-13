
package br.com.deckmaster.model;

	public class Cliente {
	    
	    // 1. Atributos
	    private int id;
	    private String nome;
	    private String email;
	    private String telefone;

	    
	    public Cliente() {
	    }

	    // construtorr
	    public Cliente(int id, String nome, String email, String telefone) {
	        this.id = id;
	        this.nome = nome;
	        this.email = email;
	        this.telefone = telefone;
	    }

	    // 4. Getters e Setters
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getTelefone() {
	        return telefone;
	    }

	    public void setTelefone(String telefone) {
	        this.telefone = telefone;
	    }

}
