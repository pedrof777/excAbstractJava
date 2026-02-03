package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class PessoaFisica extends Pessoa{
  private Long idade;
  private Long anoNascimento;
  private String sexo;
  private String cargo;
  private String formacaoAcademica;

  public Long getIdade() {
    return idade;
  }

  public void setIdade(Long idade) {
    this.idade = idade;
  }

  public Long getAnoNascimento() {
    return anoNascimento;
  }

  public void setAnoNascimento(Long anoNascimento) {
    this.anoNascimento = anoNascimento;
  }

  public String getSexo() {
    return sexo;
  }

  public void setSexo(String sexo) {
    this.sexo = sexo;
  }

  public String getCargo() {
    return cargo;
  }

  public void setCargo(String cargo) {
    this.cargo = cargo;
  }

  public String getFormacaoAcademica() {
    return formacaoAcademica;
  }

  public void setFormacaoAcademica(String formacaoAcademica) {
    this.formacaoAcademica = formacaoAcademica;
  }
}
