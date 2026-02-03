package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class PessoaJuridica extends Pessoa{
  private Long cnpj;
  private String razaoSocial;
  private String atividadeExercida;
  private Long anoFundacao;
  private Long quantidadeColaborador;

  public Long getCnpj() {
    return cnpj;
  }

  public void setCnpj(Long cnpj) {
    this.cnpj = cnpj;
  }

  public String getRazaoSocial() {
    return razaoSocial;
  }

  public void setRazaoSocial(String razaoSocial) {
    this.razaoSocial = razaoSocial;
  }

  public String getAtividadeExercida() {
    return atividadeExercida;
  }

  public void setAtividadeExercida(String atividadeExercida) {
    this.atividadeExercida = atividadeExercida;
  }

  public Long getAnoFundacao() {
    return anoFundacao;
  }

  public void setAnoFundacao(Long anoFundacao) {
    this.anoFundacao = anoFundacao;
  }

  public Long getQuantidadeColaborador() {
    return quantidadeColaborador;
  }

  public void setQuantidadeColaborador(Long quantidadeColaborador) {
    this.quantidadeColaborador = quantidadeColaborador;
  }
}
