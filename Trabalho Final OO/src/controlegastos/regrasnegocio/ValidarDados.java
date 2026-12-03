package controlegastos.regrasnegocio;

import controlegastos.excecoes.NomeInvalidoOuNuloException;

public class ValidarDados {
    private static boolean validarTexto(String texto) {
        return texto == null || texto.isBlank();
    }

    public static void ValidarNome(String nome) throws NomeInvalidoOuNuloException{
        if (validarTexto(nome)) {
            throw new NomeInvalidoOuNuloException("recusado; Nome InvalidoOuNulo\n");
        }
    }

    public static void ValidarDescricao(String descricao) throws NomeInvalidoOuNuloException{
        if (validarTexto(descricao)) {
            throw new NomeInvalidoOuNuloException("recusado; Descrição InvalidoOuNulo\n");
        }
    }
}
