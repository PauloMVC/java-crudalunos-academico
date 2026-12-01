/*Projeto CRUD: Cadastro de Alunos
Integrantes:
Paulo Marcelo Vieira de Carvalho
Lucas Yoshiharu Carvalho Misugui
Bruno Alves Ferreira
Renan Pietro Teixeira de Farias Santos
Pedro Henrique Gonçalves Mendes
 */


import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;

public class CrudMenuCsv extends JFrame {
    static final Path ARQUIVO = Path.of("alunos.csv");
    private final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Nome", "Idade", "Curso", "Matrícula"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabela = new JTable(modelo);
    private final TableRowSorter<DefaultTableModel> filtro = new TableRowSorter<>(modelo);
    private final JTextField[] campos = {new JTextField(), new JTextField(), new JTextField(), new JTextField()};
    private final JTextField pesquisa = new JTextField();
    private final JLabel status = new JLabel();
    public CrudMenuCsv() {
        super("Cadastro de Alunos - Grupo 3");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 540); setLocationRelativeTo(null);
        JPanel raiz = new JPanel(new BorderLayout(10,10));
        raiz.setBorder(BorderFactory.createEmptyBorder(15,15,15,15)); setContentPane(raiz);
        JPanel topo = new JPanel(new BorderLayout(8,8));
        JLabel titulo = new JLabel("Sistema de Gerenciamento de Alunos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 22f)); topo.add(titulo, BorderLayout.NORTH);
        JPanel formulario = new JPanel(new GridLayout(2,4,8,8));
        String[] rotulos = {"Nome", "Idade", "Curso", "Matrícula"};
        for(int i=0;i<4;i++){ formulario.add(new JLabel(rotulos[i])); formulario.add(campos[i]); }
        topo.add(formulario, BorderLayout.CENTER);
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        botao(botoes,"Cadastrar",()->alterar(false)); botao(botoes,"Atualizar",()->alterar(true));
        botao(botoes,"Remover",this::remover); botao(botoes,"Limpar",this::limpar);
        botao(botoes,"Popular (50)",this::popular); topo.add(botoes, BorderLayout.SOUTH);
        raiz.add(topo, BorderLayout.NORTH);
        JPanel centro = new JPanel(new BorderLayout(5,5));
        JPanel busca = new JPanel(new BorderLayout(8,0)); busca.add(new JLabel("Pesquisar:"),BorderLayout.WEST); busca.add(pesquisa);
        centro.add(busca,BorderLayout.NORTH); centro.add(new JScrollPane(tabela)); raiz.add(centro); raiz.add(status,BorderLayout.SOUTH);
        tabela.setRowSorter(filtro); tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); tabela.setRowHeight(24);
        tabela.getSelectionModel().addListSelectionListener(e->{ if(!e.getValueIsAdjusting() && selecionado()>=0) for(int i=0;i<4;i++) campos[i].setText(modelo.getValueAt(selecionado(),i).toString()); });
        pesquisa.getDocument().addDocumentListener(new DocumentListener(){ public void insertUpdate(DocumentEvent e){filtrar();} public void removeUpdate(DocumentEvent e){filtrar();} public void changedUpdate(DocumentEvent e){filtrar();} });
        carregar();
    }
    private void botao(JPanel p,String nome,Runnable acao){ JButton b=new JButton(nome); b.addActionListener(e->acao.run()); p.add(b); }
    private void filtrar(){ filtro.setRowFilter(RowFilter.regexFilter("(?i)"+java.util.regex.Pattern.quote(pesquisa.getText()))); }
    private int selecionado(){ int i=tabela.getSelectedRow(); return i<0?-1:tabela.convertRowIndexToModel(i); }
    private void mensagem(String s){ JOptionPane.showMessageDialog(this,s); }
    private void limpar(){ tabela.clearSelection(); for(JTextField c:campos)c.setText(""); }
    static List<String> ler() throws IOException { return Files.exists(ARQUIVO)?Files.readAllLines(ARQUIVO):new ArrayList<>(); }
    static void escrever(List<String> linhas) throws IOException { Files.write(ARQUIVO,linhas); }
    private void carregar(){ try { List<String> linhas=ler(); modelo.setRowCount(0); for(String linha:linhas){ String[] d=linha.split(",",-1); if(d.length==4)modelo.addRow(d); } status.setText("Total de alunos: "+modelo.getRowCount()); }catch(IOException e){mensagem("Erro ao ler: "+e.getMessage());} }
    private List<String> registros(){ List<String> lista=new ArrayList<>(); for(int r=0;r<modelo.getRowCount();r++){String[] d=new String[4];for(int c=0;c<4;c++)d[c]=modelo.getValueAt(r,c).toString();lista.add(String.join(",",d));}return lista; }
    private void salvar(List<String> lista){ try{ escrever(lista); carregar(); limpar(); }catch(IOException e){mensagem("Erro ao salvar: "+e.getMessage());} }
    private void alterar(boolean atualizar){ int linha=selecionado(); if(atualizar && linha<0){mensagem("Selecione um aluno.");return;} String[] d=new String[4]; for(int i=0;i<4;i++){d[i]=campos[i].getText().trim();if(d[i].isEmpty()||d[i].contains(",")||d[i].contains("\n")||d[i].contains("\r")){mensagem("Preencha todos os campos sem vírgulas ou quebras de linha.");return;}} try{if(Integer.parseInt(d[1])<=0)throw new NumberFormatException();}catch(NumberFormatException e){mensagem("Informe uma idade inteira positiva.");return;} if(!d[3].matches("[0-9]+")){mensagem("A matrícula deve conter apenas números.");return;} for(int i=0;i<modelo.getRowCount();i++)if((!atualizar||i!=linha)&&d[3].equals(modelo.getValueAt(i,3))){mensagem("Matrícula já cadastrada.");return;} List<String> lista=registros(); if(atualizar)lista.set(linha,String.join(",",d));else lista.add(String.join(",",d)); salvar(lista); }
    private void remover(){int i=selecionado();if(i<0){mensagem("Selecione um aluno.");return;}if(JOptionPane.showConfirmDialog(this,"Excluir o aluno selecionado?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){List<String> lista=registros();lista.remove(i);salvar(lista);}}
    private void popular(){try{CsvPopulator.popularArquivoCsv();carregar();limpar();mensagem("50 alunos adicionados.");}catch(IOException e){mensagem("Erro: "+e.getMessage());}}
    public static void main(String[] args){SwingUtilities.invokeLater(()->new CrudMenuCsv().setVisible(true));}
}
