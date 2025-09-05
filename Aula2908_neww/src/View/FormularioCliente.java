package View;

import javax.swing.JLabel;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class FormularioCliente extends JFrame {
	
	 private JLabel lbNome, lbCurso,lbSerie, lbQuestao1, lbQuestao2, lbQuestao3, lbQuestao4, lbQuestao5, lbImagem, lbImagem2, lbImagem3;
	    private JTextField txNome;
	    private JButton btExibir;
	    
	    private JRadioButton rbR1, rbR2, rbR3, rbR4, rbR5;
	    private ButtonGroup bgRespostasQuestao1;
	    
	    private JRadioButton rbR01, rbR02, rbR03, rbR04, rbR05;
	    private ButtonGroup bgRespostasQuestao2;
	    
	    private JRadioButton rbR001, rbR002, rbR003, rbR004, rbR005;
	    private ButtonGroup bgRespostasQuestao3;
	    
	    private JRadioButton rbR0001, rbR0002, rbR0003, rbR0004, rbR0005;
	    private ButtonGroup bgRespostasQuestao4;
	    
	    private JRadioButton rbR00001, rbR00002, rbR00003, rbR00004, rbR00005;
	    private ButtonGroup bgRespostasQuestao5;
	    
	    
	 // ComboBox para curso
	    private JComboBox<String> cbCurso, cbSerie;
	    
	    
	    
	    public FormularioCliente() {
	    	
	    	// Configurações da janela
	        setTitle("Quiz Animal");
	        setSize(1150,1300);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setResizable(false);
	        setLayout(null);
	        getContentPane().setBackground(Color.white);
	    	
	        lbImagem = new JLabel(new ImageIcon("C:\\Users\\Aluno\\Desktop\\Aula2908_new\\imagens\\img1.png"));
	        lbImagem.setBounds(550, 450, 650, 600); 
	        add(lbImagem); 
	        
	        lbImagem2 = new JLabel(new ImageIcon("C:\\Users\\Aluno\\Desktop\\Aula2908_new\\imagens\\img2.png"));
	        lbImagem2.setBounds(-90, 450, 650, 600); 
	        add(lbImagem2); 
	        
	        lbImagem3 = new JLabel(new ImageIcon("C:\\Users\\Aluno\\Desktop\\Aula2908_new\\imagens\\img3.png"));
	        lbImagem3.setBounds(235, 450, 650, 700); 
	        add(lbImagem3);
	        
	        lbNome = new JLabel("Quiz Sobre a cadeia alimentar");
	        lbNome.setBounds(50,10,200,30);
	        add(lbNome); 
	        
	        
	       
	     // Label e TextField para nome
	        lbNome = new JLabel("Digite o seu nome:");
	        lbNome.setBounds(50,50,200,30);
	        add(lbNome);
	        
	        txNome = new JTextField();
	        txNome.setBounds(190,50,150,30);
	        add(txNome);
	        
	        
	        // Label para curso
	        lbCurso = new JLabel("Curso:");
	        lbCurso.setBounds(400,50,200,30);
	        add(lbCurso);
	        
	        // ComboBox para curso
	        String[] cursos = {"Selecione", "DS", "ADM", "QUIM", "NUTRI", "INFO"};
	        cbCurso = new JComboBox<>(cursos);
	        cbCurso.setBounds(480,50,150,30);
	        add(cbCurso);
	        
	        // Label para Serie
	        lbSerie = new JLabel("Serie:");
	        lbSerie.setBounds(690,50,200,30);
	        add(lbSerie);
	        
	        // ComboBox para Serie
	        String[] Serie = {"Selecione", "1º", "2º", "3º", "Modular"};
	        cbSerie = new JComboBox<>(Serie);
	        cbSerie.setBounds(770,50,150,30);
	        add(cbSerie);
	        
	        
	        
	        
	     // Label para Questão 1
	        lbQuestao1 = new JLabel("Questão 1: O que é cadeia alimentar?");
	        	lbQuestao1.setBounds(50, 100, 600, 60); 
	        	add(lbQuestao1);
	        
	     // RadioButtons para período
	        rbR1 = new JRadioButton("Transferência de energia");
	        rbR1.setBounds(50,150,200,30);
	        rbR1.setBackground(Color.LIGHT_GRAY);
	        add(rbR1);
	        
	        rbR2 = new JRadioButton("Rede de rios e lagos");
	        rbR2.setBounds(260,150,200,30);
	        rbR2.setBackground(Color.LIGHT_GRAY);
	        add(rbR2);
	        
	        rbR3 = new JRadioButton("Conjunto de animais");
	        rbR3.setBounds(470,150,200,30);
	        rbR3.setBackground(Color.LIGHT_GRAY);
	        add(rbR3);
	        
	        rbR4 = new JRadioButton("Apenas plantas");
	        rbR4.setBounds(680,150,200,30);
	        rbR4.setBackground(Color.LIGHT_GRAY);
	        add(rbR4);
	        
	        rbR5 = new JRadioButton("Apenas predadores");
	        rbR5.setBounds(890,150,200,30);
	        rbR5.setBackground(Color.LIGHT_GRAY);
	        add(rbR5);
	        
	        // Agrupando Questão 1
	        bgRespostasQuestao1 = new ButtonGroup();
	        bgRespostasQuestao1.add(rbR1);
	        bgRespostasQuestao1.add(rbR2);
	        bgRespostasQuestao1.add(rbR3);
	        bgRespostasQuestao1.add(rbR4);
	        bgRespostasQuestao1.add(rbR5);
	        
	        
	        
	        
	        // Label para Questão 2
	        lbQuestao2 = new JLabel("Questão 2: Quem ocupa o primeiro nível da cadeia alimentar?");
	        	lbQuestao2.setBounds(50, 190, 600, 60); 
	        	add(lbQuestao2);
	        
	     // RadioButtons para Questão 2
	        rbR01 = new JRadioButton("Carnívoros");
	        rbR01.setBounds(50,240,200,30);
	        rbR01.setBackground(Color.LIGHT_GRAY);
	        add(rbR01);
	        
	        rbR02 = new JRadioButton("Produtores");
	        rbR02.setBounds(260,240,200,30);
	        rbR02.setBackground(Color.LIGHT_GRAY);
	        add(rbR02);
	        
	        rbR03 = new JRadioButton("Herbívoros");
	        rbR03.setBounds(470,240,200,30);
	        rbR03.setBackground(Color.LIGHT_GRAY);
	        add(rbR03);
	        
	        rbR04 = new JRadioButton("Decompositores");
	        rbR04.setBounds(680,240,200,30);
	        rbR04.setBackground(Color.LIGHT_GRAY);
	        add(rbR04);
	        
	        rbR05 = new JRadioButton("Omnívoros");
	        rbR05.setBounds(890,240,200,30);
	        rbR05.setBackground(Color.LIGHT_GRAY);
	        add(rbR05);
	        
	        // Agrupando Questão 2
	        bgRespostasQuestao2 = new ButtonGroup();
	        bgRespostasQuestao2.add(rbR01);
	        bgRespostasQuestao2.add(rbR02);
	        bgRespostasQuestao2.add(rbR03);
	        bgRespostasQuestao2.add(rbR04);
	        bgRespostasQuestao2.add(rbR05);
	        
	        
	        
	        
	     // Label para Questão 3
	        lbQuestao3 = new JLabel("Questão 3: Consumidores primários se alimentam de quem?");
	        	lbQuestao3.setBounds(50, 280, 600, 60); 
	        	add(lbQuestao3);
	        
	     // RadioButtons para Questão 3
	        rbR001 = new JRadioButton("Carnívoros");
	        rbR001.setBounds(50,330,200,30);
	        rbR001.setBackground(Color.LIGHT_GRAY);
	        add(rbR001);
	        
	        rbR002 = new JRadioButton("Omnívoros");
	        rbR002.setBounds(260,330,200,30);
	        rbR002.setBackground(Color.LIGHT_GRAY);
	        add(rbR002);
	        
	        rbR003 = new JRadioButton("Decompositores");
	        rbR003.setBounds(470,330,200,30);
	        rbR003.setBackground(Color.LIGHT_GRAY);
	        add(rbR003);
	        
	        rbR004 = new JRadioButton("Produtores");
	        rbR004.setBounds(680,330,200,30);
	        rbR004.setBackground(Color.LIGHT_GRAY);
	        add(rbR004);
	        
	        rbR005 = new JRadioButton("Predadores");
	        rbR005.setBounds(890,330,200,30);
	        rbR005.setBackground(Color.LIGHT_GRAY);
	        add(rbR005);
	        
	        // Agrupando Questão 3
	        bgRespostasQuestao3 = new ButtonGroup();
	        bgRespostasQuestao3.add(rbR001);
	        bgRespostasQuestao3.add(rbR002);
	        bgRespostasQuestao3.add(rbR003);
	        bgRespostasQuestao3.add(rbR004);
	        bgRespostasQuestao3.add(rbR005);
	        
	        
	        	        
		     // Label para Questão 4
	        lbQuestao4 = new JLabel("Questão 4: Qual a função dos decompositores?");
	        	lbQuestao4.setBounds(50, 370, 600, 60); 
	        	add(lbQuestao4);
	        
	     // RadioButtons para Questão 4
	        rbR0001 = new JRadioButton("Reciclar nutrientes");
	        rbR0001.setBounds(50,420,200,30);
	        rbR0001.setBackground(Color.LIGHT_GRAY);
	        add(rbR0001);
	        
	        rbR0002 = new JRadioButton("Comer carnívoros");
	        rbR0002.setBounds(260,420,200,30);
	        rbR0002.setBackground(Color.LIGHT_GRAY);
	        add(rbR0002);
	        
	        rbR0003 = new JRadioButton("Produzir energia solar");
	        rbR0003.setBounds(470,420,200,30);
	        rbR0003.setBackground(Color.LIGHT_GRAY);
	        add(rbR0003);
	        
	        rbR0004 = new JRadioButton("Criar oxigênio");
	        rbR0004.setBounds(680,420,200,30);
	        rbR0004.setBackground(Color.LIGHT_GRAY);
	        add(rbR0004);
	        
	        rbR0005 = new JRadioButton("Ser presa dos herbívoros");
	        rbR0005.setBounds(890,420,200,30);
	        rbR0005.setBackground(Color.LIGHT_GRAY);
	        add(rbR0005);
	        
	        // Agrupando Questão 4
	        bgRespostasQuestao4 = new ButtonGroup();
	        bgRespostasQuestao4.add(rbR0001);
	        bgRespostasQuestao4.add(rbR0002);
	        bgRespostasQuestao4.add(rbR0003);
	        bgRespostasQuestao4.add(rbR0004);
	        bgRespostasQuestao4.add(rbR0005);
	        
	        
	        
	        
	     // Label para Questão 5
	        lbQuestao5 = new JLabel("Questão 5: O que ocorre se um elo da cadeia sumir?");
	        	lbQuestao5.setBounds(50, 460, 600, 60); 
	        	add(lbQuestao5);
	        
	     // RadioButtons para Questão 5
	        rbR00001 = new JRadioButton("Nada muda");
	        rbR00001.setBounds(50,510,200,30);
	        rbR00001.setBackground(Color.LIGHT_GRAY);
	        add(rbR00001);
	        
	        rbR00002 = new JRadioButton("Equilíbrio aumenta");
	        rbR00002.setBounds(260,510,200,30);
	        rbR00002.setBackground(Color.LIGHT_GRAY);
	        add(rbR00002);
	        
	        rbR00003 = new JRadioButton("Desequilíbrio");
	        rbR00003.setBounds(470,510,200,30);
	        rbR00003.setBackground(Color.LIGHT_GRAY);
	        add(rbR00003);
	        
	        rbR00004 = new JRadioButton("Mais energia");
	        rbR00004.setBounds(680,510,200,30);
	        rbR00004.setBackground(Color.LIGHT_GRAY);
	        add(rbR00004);
	        
	        rbR00005 = new JRadioButton("Mais produtores");
	        rbR00005.setBounds(890,510,200,30);
	        rbR00005.setBackground(Color.LIGHT_GRAY);
	        add(rbR00005);
	        
	        // Agrupando Questão 5
	        bgRespostasQuestao5 = new ButtonGroup();
	        bgRespostasQuestao5.add(rbR00001);
	        bgRespostasQuestao5.add(rbR00002);
	        bgRespostasQuestao5.add(rbR00003);
	        bgRespostasQuestao5.add(rbR00004);
	        bgRespostasQuestao5.add(rbR00005);
	        
	        
	        
	        //botao final
	        btExibir = new JButton();
			btExibir.setText("Avaliar");
			btExibir.setBounds(505,600,120,30);
			btExibir.setForeground(Color.WHITE); //cor do texto
			btExibir.setBackground(Color.black); // cor do fundo do botão
			btExibir.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					
					 String nome = txNome.getText().trim();
		                
		                if(nome.isEmpty()) {
		                    JOptionPane.showMessageDialog(null,"Por favor, digite um nome.");
		                    return;
		                }
		                
		             // Verifica curso selecionado
		                String cursoSelecionado = (String) cbCurso.getSelectedItem();
		                if(cursoSelecionado.equals("Selecione")) {
		                    JOptionPane.showMessageDialog(null,"Por favor, selecione um curso.");
		                    return;
		                }

		                // Verifica série selecionada
		                String serieSelecionada = (String) cbSerie.getSelectedItem();
		                if(serieSelecionada.equals("Selecione")) {
		                    JOptionPane.showMessageDialog(null,"Por favor, selecione uma série.");
		                    return;
		                }

		                
		                int pontos = 0;
		                
		                
		                //Questao 1
		                String lbQuestao1 = "";
		                if(rbR1.isSelected()) {
		                	lbQuestao1 = "Correto" ;
		                	pontos++;
		                } else if(rbR2.isSelected()) {
		                	lbQuestao1 = "Errado";
		                } else if(rbR3.isSelected()) {
		                	lbQuestao1 = "Errado";
		                }else if(rbR4.isSelected()) {
		                	lbQuestao1 = "Errado";
		                }else if(rbR5.isSelected()) {
		                	lbQuestao1 = "Errado";
		                } else {
		                	lbQuestao1 = "Não Respondida";
		                }
		                
		                
		                //Questao 2
		                String lbQuestao2 = "";
		                if(rbR01.isSelected()) {
		                	lbQuestao2 = "Errado";
		                } else if(rbR02.isSelected()) {
		                	lbQuestao2 = "Correto";
		                	pontos++;
		                } else if(rbR03.isSelected()) {
		                	lbQuestao2 = "Errado";
		                }else if(rbR04.isSelected()) {
		                	lbQuestao2 = "Errado";
		                }else if(rbR05.isSelected()) {
		                	lbQuestao2 = "Errado";
		                } else {
		                	lbQuestao2 = "Não Respondida";
		                }
		                
		                
		                //Questao 3
		                String lbQuestao3 = "";
		                if(rbR001.isSelected()) {
		                	lbQuestao3 = "Errado";
		                } else if(rbR002.isSelected()) {
		                	lbQuestao3 = "Errado";
		                } else if(rbR003.isSelected()) {
		                	lbQuestao3 = "Errado";
		                }else if(rbR004.isSelected()) {
		                	lbQuestao3 = "Correto";
		                	pontos++;
		                }else if(rbR005.isSelected()) {
		                	lbQuestao3 = "Errado";
		                } else {
		                	lbQuestao3 = "Não Respondida";
		                }
		                
		                
		                //Questao 4
		                String lbQuestao4 = "";
		                if(rbR0001.isSelected()) {
		                	lbQuestao4 = "Correto";
		                	pontos++;
		                } else if(rbR0002.isSelected()) {
		                	lbQuestao4 = "Errado";
		                } else if(rbR0003.isSelected()) {
		                	lbQuestao4 = "Errado";
		                }else if(rbR0004.isSelected()) {
		                	lbQuestao4 = "Errado";
		                }else if(rbR0005.isSelected()) {
		                	lbQuestao4 = "Errado";
		                } else {
		                	lbQuestao4 = "Não Respondida";
		                }
		                
		                
		                //Questao 5
		                String lbQuestao5 = "";
		                if(rbR00001.isSelected()) {
		                	lbQuestao5 = "Errado";
		                } else if(rbR00002.isSelected()) {
		                	lbQuestao5 = "Errado";
		                } else if(rbR00003.isSelected()) {
		                	lbQuestao5 = "Correto";
		                	pontos++;
		                }else if(rbR00004.isSelected()) {
		                	lbQuestao5 = "Errado";
		                }else if(rbR00005.isSelected()) {
		                	lbQuestao5 = "Errado";
		                } else {
		                	lbQuestao5 = "Não Respondida";
		                }
		                
		                
		                String media = "";
		                if(pontos <= 1) {
		                	media = "I";
		                } else if(pontos == 2){
		                	media = "I";
		                } else if(pontos == 3) {
		                	media = "R";		                	
		                }else if(pontos == 4) {
		                	media = "B";
		                } else {
		                	media = "MB";
		                }
		                
		                
		                String boletim = "";
		                if(pontos <= 1) {
		                	boletim = "Reprovado";
		                } else if(pontos == 2){
		                	boletim = "Reprovado";
		                } else if(pontos == 3) {
		                	boletim = "Aprovado";		                	
		                }else if(pontos == 4) {
		                	boletim = "Aprovado";
		                } else {
		                	boletim = "Aprovado";
		                }
		                
		             // Verifica curso selecionado
		                String cursos = (String) cbCurso.getSelectedItem();
		                if(cursos.equals("Selecione")) {
		                    cursos = "Não informado";
		                }
		                
		                // Verifica Serie selecionado
		                String Serie = (String) cbSerie.getSelectedItem();
		                if(Serie.equals("Selecione")) {
		                    Serie = "Não informado";
		                }
    
		             // Exibe informações
		                JOptionPane.showMessageDialog(null,
		                        "Nome do candidato: " + nome +
		                        "\n Curso do Candidato: " + cursos +
		                        "\n Serie do Candidato: " + Serie +
		                        "\n --------------------------------------- "  +
		                        "\n" +
		                        "\nQuestão 1: " + lbQuestao1 +
		                        "\n Resposta correta: Transfêrencia de energia (A)" +
		                        "\n" +
		                        "\nQuestão 2: " + lbQuestao2 +
		                        "\n Resposta correta: Produtores (B)" +
		                        "\n" +
		                        "\nQuestão 3: " + lbQuestao3 +
		                        "\n Resposta correta: Produtores (D)" +
		                        "\n" +
		                        "\nQuestão 4: " + lbQuestao4 +
		                        "\n Resposta correta: Reciclar nutrientes (A)" +
		                        "\n" +
		                        "\nQuestão 5: " + lbQuestao5 +
		                        "\n Resposta correta: Desiquilíbrio  (C)" +
		                        "\n" +
		                        "\n --------------------------------------- "  +
		                        "\n A sua pontuação é: " + pontos + "/5" +
		                        "\n Sendo assim a sua Media é: " + media +
		                        "\n Portanto você esta: " + boletim);
					
				}
			});
			add(btExibir);
			
	        setVisible(true);
	    }

}
