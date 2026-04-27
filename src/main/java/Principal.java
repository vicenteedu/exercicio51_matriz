
import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {
        int atleta [] [] = new int [3][2];
        for (int i = 0; i<3; i++){
            atleta[i][0] = Integer.parseInt(JOptionPane.showInputDialog("Digite o número do atleta: "));
            atleta[i][1] = Integer.parseInt(JOptionPane.showInputDialog("Digite a altura do atleta: "));
    }
        //a) o número e a altura do atleta mais alto.
        int numero = atleta[0][0];
        int altura = atleta[0][1];
        for (int i = 1; i < 3; i++) {
            if (altura <= atleta[i][1]) {
                numero = atleta[i][0];
                altura = atleta[i][1];
            }
        }
        
        //b) a altura média do grupo de atletas.
        JOptionPane.showMessageDialog(null, "O Atleta mais alto é " + numero + "\n E sua altura é " + altura);
        int soma = 0;
        for (int i = 0; i < 3; i++) {
            soma += atleta[i][1];
        }
        
        //c) o número de atletas com altura menor que 178 cm.
        double media = soma / 3d;
        JOptionPane.showMessageDialog(null, "A media das alturas é " + media);
        int menor = 0;
        for (int i = 0; i < 3; i++) {
            if (atleta[i][1] < 178) {
                menor++;
            }
        }
        JOptionPane.showMessageDialog(null, "O número de Atletas com alturama menor de 178 é " + menor);
}}
