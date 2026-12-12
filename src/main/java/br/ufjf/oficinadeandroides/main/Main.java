package br.ufjf.oficinadeandroides.main;

import br.ufjf.oficinadeandroides.oficina.Oficina;

/**
 * Ponto de entrada do sistema: cria a oficina, carrega os arquivos de dados/ e abre o menu.
 *
 * @author Caio Bertelli
 */
public class Main {

    public static void main(String[] args) {
        Oficina oficina = new Oficina();
        MenuConsole menu = new MenuConsole(oficina);
        menu.carregarDadosIniciais();
        menu.executar();
    }
}
