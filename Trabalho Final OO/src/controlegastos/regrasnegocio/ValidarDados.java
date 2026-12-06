package controlegastos.regrasnegocio;

import controlegastos.excecoes.CaracterInvalidoException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;


public class ValidarDados {
    private static boolean validarTexto(String texto) {
        return texto == null || texto.isBlank();
    }

    // Verifica se o usuario esta usando apenas letras maiusculas ou minusculas para definir nome e descrição
    private static boolean validarCaracteres(String texto) throws CaracterInvalidoException{
    	String caracteresInvalidos = "";
        for(int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            boolean letrasM = ( (c >= 65 && c <= 90) || (c >= 97 && c <= 122) || c == 32 );

            if(!letrasM){
            	//verifica se ha
            	if (!caracteresInvalidos.isEmpty()) {
                    caracteresInvalidos += ", ";
                }
            	caracteresInvalidos += c;
            }
        }
        if (!caracteresInvalidos.isEmpty()) {
            try {
                throw new CaracterInvalidoException("Recusado; Caracteres inválidos encontrados: " + caracteresInvalidos);
            } catch (CaracterInvalidoException e) {
                throw e;
            }
        }
        return false;
    }

    // Verifica se o tamanho das Strings para nome e descrição não ultrapassaram o limite
    private static boolean validarTamanho(String texto) {
        return (texto.length() > 25);
    }

    public static void ValidarNome(String nome) throws NomeInvalidoOuNuloException{
        if (validarTexto(nome)) {
            throw new NomeInvalidoOuNuloException("Recusada; Nome InvalidoOuNulo\n");
        }
        if (validarTamanho(nome)){
            throw new NomeInvalidoOuNuloException("Recusada; Tamanho exedido Invalido\n"
                    + "Não ultrapase de 25 caracteres\n");
        }
        if (validarCaracteres(nome)) {
            throw new NomeInvalidoOuNuloException("Recusada; Caractere(s) Invalido(s)\n"
                    + "Não use caracteres especiais\n");
        }
    }

    public static void ValidarDescricao(String descricao) throws NomeInvalidoOuNuloException{
        if (validarTexto(descricao)) {
            throw new NomeInvalidoOuNuloException("Recusada; Descrição InvalidoOuNulo\n");
        }
        if (validarTamanho(descricao)){
            throw new NomeInvalidoOuNuloException("Recusada; Tamanho exedido Invalido\n"
                    + "Não ultrapase de 25 caracteres\n");
        }
        if (validarCaracteres(descricao)) {
            throw new NomeInvalidoOuNuloException("Recusada; Caractere(s) Invalido(s)\n"
                    + "Não use caracteres especiais\n");
        }
    }
}
