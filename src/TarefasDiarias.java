import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class TarefasDiarias extends JFrame {

    private ArrayList<String> listaTarefas;
    private JTextArea areaTexto;

    public TarefasDiarias() {
        listaTarefas = new ArrayList<>();

        setTitle("Gerenciador de Tarefas Diárias");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaTexto.setBackground(new Color(230, 240, 255)); // azul clarinho
        JScrollPane scroll = new JScrollPane(areaTexto);
        JPanel painelBotoes = new JPanel(new GridLayout(8, 1, 5, 5));
        painelBotoes.setBackground(new Color(200, 220, 255)); // azul claro
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnEditar = new JButton("Editar");
        JButton btnRemover = new JButton("Remover");
        JButton btnVisualizar = new JButton("Visualizar");
        JButton btnVerificarVazia = new JButton("Lista Vazia?");
        JButton btnQuantidade = new JButton("Quantidade");
        JButton btnOrdenar = new JButton("Ordenar A-Z");
        JButton btnExcluirTudo = new JButton("Excluir Tudo");
        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnVisualizar);
        painelBotoes.add(btnVerificarVazia);
        painelBotoes.add(btnQuantidade);
        painelBotoes.add(btnOrdenar);
        painelBotoes.add(btnExcluirTudo);
        setLayout(new BorderLayout(0, 0));
        add(scroll, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.WEST);
        btnAdicionar.addActionListener(e -> adicionarTarefa());
        btnEditar.addActionListener(e -> editarTarefa());
        btnRemover.addActionListener(e -> removerTarefa());
        btnVisualizar.addActionListener(e -> visualizarTarefas());
        btnVerificarVazia.addActionListener(e -> verificarListaVazia());
        btnQuantidade.addActionListener(e -> mostrarQuantidade());
        btnOrdenar.addActionListener(e -> ordenarTarefas());
        btnExcluirTudo.addActionListener(e -> excluirTodaBase());
        getContentPane().setBackground(new Color(128,128,128));
    }

    private void adicionarTarefa() {
        String tarefa = JOptionPane.showInputDialog("Digite a nova tarefa:");
        if (tarefa != null && !tarefa.trim().isEmpty()) {
            listaTarefas.add(tarefa);
            visualizarTarefas();
        }
    }

    private void editarTarefa() {
        String indiceStr = JOptionPane.showInputDialog("Digite o índice da tarefa a editar:");
        try {
            int indice = Integer.parseInt(indiceStr);
            if (indice >= 0 && indice < listaTarefas.size()) {
                String novaDescricao = JOptionPane.showInputDialog("Digite a nova descrição:");
                if (novaDescricao != null && !novaDescricao.trim().isEmpty()) {
                    listaTarefas.set(indice, novaDescricao);
                    visualizarTarefas();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Índice inválido!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Entrada inválida!");
        }
    }

    private void removerTarefa() {
        String indiceStr = JOptionPane.showInputDialog("Digite o índice da tarefa a remover:");
        try {
            int indice = Integer.parseInt(indiceStr);
            if (indice >= 0 && indice < listaTarefas.size()) {
                listaTarefas.remove(indice);
                visualizarTarefas();
            } else {
                JOptionPane.showMessageDialog(this, "Índice inválido!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Entrada inválida!");
        }
    }

    private void visualizarTarefas() {
        if (listaTarefas.isEmpty()) {
            atualizarAreaTexto("Nenhuma tarefa cadastrada.");
        } else {
            StringBuilder sb = new StringBuilder("Lista de Tarefas:\n");
            for (int i = 0; i < listaTarefas.size(); i++) {
                sb.append(i).append(" - ").append(listaTarefas.get(i)).append("\n");
            }
            areaTexto.setText(sb.toString());
        }
    }

    private void verificarListaVazia() {
        if (listaTarefas.isEmpty()) {
            atualizarAreaTexto("A lista está vazia.");
        } else {
            atualizarAreaTexto("NÃO está vazia.");
        }
    }

    private void mostrarQuantidade() {
        atualizarAreaTexto("Quantidade de tarefas: " + listaTarefas.size());
    }

    private void ordenarTarefas() {
        Collections.sort(listaTarefas);
        visualizarTarefas();
    }

    private void excluirTodaBase() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Tem certeza que quer excluir TODAS as tarefas?",
                "Confirmação", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            listaTarefas.clear();
            atualizarAreaTexto("Todas as tarefas foram apagadas!");
        }
    }

    private void atualizarAreaTexto(String msg) {
        areaTexto.setText(msg);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TarefasDiarias().setVisible(true);
        });
    }
}
