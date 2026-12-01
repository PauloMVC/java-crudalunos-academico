import java.io.IOException;
import java.util.*;
import javax.swing.JOptionPane;

public class CsvPopulator {
    private static final String[] NOMES={"Lucas","Ana","Pedro","Julia","Bruno","Mariana","Gabriel","Beatriz","Rafael","Camila","João","Isabela"};
    private static final String[] SOBRENOMES={"Silva","Costa","Lima","Alves","Souza","Dias","Gomes","Santos","Oliveira","Mendes"};
    private static final String[] CURSOS={"Engenharia","Direito","Administração","Psicologia","Computação","Enfermagem","Pedagogia","Arquitetura"};
    public static void popularArquivoCsv() throws IOException {
        List<String> registros=CrudMenuCsv.ler(); Set<String> matriculas=new HashSet<>();
        for(String linha:registros){String[] d=linha.split(",",-1);if(d.length==4)matriculas.add(d[3]);}
        Random random=new Random(); int numero=202312345;
        for(int i=0;i<50;i++){
            while(matriculas.contains(String.valueOf(numero)))numero++;
            String matricula=String.valueOf(numero++);matriculas.add(matricula);
            String nome=NOMES[random.nextInt(NOMES.length)]+" "+SOBRENOMES[random.nextInt(SOBRENOMES.length)];
            int idade=18+random.nextInt(63);
            registros.add(nome+","+idade+","+CURSOS[random.nextInt(CURSOS.length)]+","+matricula);
        }
        CrudMenuCsv.escrever(registros);
    }
    public static void main(String[] args){try{popularArquivoCsv();JOptionPane.showMessageDialog(null,"50 alunos adicionados!");}catch(IOException e){JOptionPane.showMessageDialog(null,"Erro: "+e.getMessage());}}
}
