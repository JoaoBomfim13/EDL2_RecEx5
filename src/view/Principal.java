package view;

import controller.MdcCalcController;
import javax.swing.JOptionPane;

public class Principal {
	
	public static void main(String[] args) {
        int x = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de x"));
        int y = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de y"));
        
        MdcCalcController MdcCalc = new MdcCalcController();
        
        if (x > 0 && y > 0) {
            int result = MdcCalc.mdcCalc(x, y);
            System.out.println("O MDC de " + x + " e " + y + " é: " + result);
        } 
        
        else {
            System.out.println("Por favor, insira números inteiros positivos.");
        }
    }
}
