package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public abstract class Pessoa {
  private String nome;
  private String sobrenome;
  private Long cpf;
  private String endereco;
  private Long valorPatrimonio;

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getSobrenome() {
    return sobrenome;
  }

  public void setSobrenome(String sobrenome) {
    this.sobrenome = sobrenome;
  }

  public Long getCpf() {
    return cpf;
  }

  public void setCpf(Long cpf) {
    this.cpf = cpf;
  }

  public String getEndereco() {
    return endereco;
  }

  public void setEndereco(String endereco) {
    this.endereco = endereco;
  }

  public Long getValorPatrimonio() {
    return valorPatrimonio;
  }

  public void setValorPatrimonio(Long valorPatrimonio) {
    this.valorPatrimonio = valorPatrimonio;
  }
}
