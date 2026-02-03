package br.com.pedroferreira;

/**
 * @author Pedro Ferreira
 */

public class Main {
  public static void main(String args[]) {
    PessoaFisica pf = new PessoaFisica();
    pf.setNome("Pedro");
    pf.setSobrenome("F");
    pf.setCargo("Eletricista");
    pf.setIdade(26L);
    pf.setSexo("M");
    pf.setAnoNascimento(2000L);
    pf.setCpf(2L);
    pf.setFormacaoAcademica("Ensino superior");
    pf.setEndereco("Java-MG");
    pf.setValorPatrimonio(10L);
    imprimir(pf);

    PessoaJuridica pj = new PessoaJuridica();
    pj.setNome("Paulo");
    pj.setSobrenome("F");
    pj.setAnoFundacao(2020L);
    pj.setAtividadeExercida("Atividades de contabilidade");
    pj.setQuantidadeColaborador(20L);
    pj.setRazaoSocial("Escritório 5 estrela");
    pj.setCpf(3L);
    pj.setCnpj(45L);
    pj.setEndereco("Java-MG");
    pj.setValorPatrimonio(10L);

    imprimir(pj);
  }

  public static void imprimir(Pessoa p){
    if(p instanceof PessoaJuridica){
      PessoaJuridica pJuri = (PessoaJuridica) p;
      System.out.println(pJuri.getRazaoSocial() + " tem: " + pJuri.getQuantidadeColaborador() + " colaboradores");
    }else {
      PessoaFisica pFisica = (PessoaFisica) p;
      System.out.println(pFisica.getNome() + " Nivel de escolaridade: " + pFisica.getFormacaoAcademica());
    }

  }
}
