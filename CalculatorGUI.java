import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.DecimalFormat;

class CalculatorGUI implements ActionListener
{	 
	private JTextField display;
	private Calculator calci;

	private String operator = null;
	private double firstOperand = 0;
	private boolean startNewNumber = true;
	private String[] gridButtons= {
		"7","8","9","/",
		"4","5","6","*",
		"1","2","3","-",
		"0",".","=","+"
	};


	public CalculatorGUI(){
		calci = new Calculator();  
		JFrame frame = new JFrame("MY CALCULATOR");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(320,400);
		frame.setLayout(new BorderLayout(10,10));
		frame.setLocationRelativeTo(null);
		
		//NORTH PANEL TEXTFIELD FOR THE TEXT FIELD

		JPanel northPanel = new JPanel(new BorderLayout(10,10));
		display = new JTextField("0");
		display.setEditable(false);
		display.setHorizontalAlignment(JTextField.RIGHT);
		display.setFont(new Font("Arial", Font.BOLD,28));
		display.setPreferredSize(new Dimension(0,27));
		northPanel.add(display, BorderLayout.CENTER);

		  //Back button and the clear button
		  
		 JPanel topControl = new JPanel(new FlowLayout(FlowLayout.RIGHT,5,0));
		 JButton backBtn = new JButton("<-");
		 JButton clearBtn = new JButton("C");
		 backBtn.setActionCommand("BACK");
		 clearBtn.setActionCommand("C");
		 backBtn.addActionListener(this);
		 clearBtn.addActionListener(this);
		 topControl.add(backBtn);
		 topControl.add(clearBtn);
		 northPanel.add(topControl, BorderLayout.NORTH);

		 //North panel is been added

		frame.add(northPanel , BorderLayout.NORTH);

		JPanel gridPanel = new JPanel(new GridLayout(4,4,10,10));
		for(String lbl : gridButtons) {
			JButton btn = new JButton(lbl);
			btn.setActionCommand(lbl);
			btn.addActionListener(this);
			gridPanel.add(btn);
		}
		gridPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
		//grid panel is add to frame
		frame.add(gridPanel, BorderLayout.CENTER);


		frame.setVisible(true);
		
	}


	public String formatResult(double value){
		DecimalFormat d = new DecimalFormat("0.########");
		return d.format(value);
	}

	public void actionPerformed(ActionEvent e ){
		String cmd = e.getActionCommand();

		if(cmd.matches("[0-9]")||".".equals(cmd)){
			handleNumberInput(cmd);
			return;
		}

		if("C".equals(cmd)){
			clearAll();
			return;
		}
		
		if("BACK".equals(cmd)){
			backspace();
			return;
		}

		if(cmd.matches("[+-/*]"))
			{
			operatorPressed(cmd);
			return;
		}
		if("=".equals(cmd)){
			calculateResult();
			return;
		}
	}

	private void handleNumberInput(String digit){
		if(startNewNumber){
			if(".".equals(digit)){
				display.setText("0.");
			}else{
				display.setText(digit);
			}
			startNewNumber = false;
		}else{
			if(".".equals(digit) && display.getText().contains(".")){
				return;
			}
			display.setText(display.getText()+digit);
		}
		
	}

	public void clearAll(){
		display.setText("0");
		firstOperand = 0 ; 
		operator = null;
		startNewNumber = true;
	}

	public void backspace(){
		String text = display.getText();
		if(text.length()<=1){
			display.setText("0");
			startNewNumber=true;
		}else{
			display.setText(text.substring(0,text.length()-1));
		}
	}

	public void operatorPressed(String op){
		try{
			firstOperand = Double.parseDouble(display.getText());
		}catch(NumberFormatException ex){
			JOptionPane.showMessageDialog(null,"Enter the valid number");
			return;
		}
		operator = op;
		startNewNumber = true;
		display.setText(
	}

	public void calculateResult(){
		if(operator == null){
			return;
		}
		try{
			double secoundOperend = Double.parseDouble(display.getText());
			double result = 0 ;
			switch(operator){
				case "+":
					result = calci.add(firstOperand,secoundOperend);
					break;
				case "-":
					result = calci.sub(firstOperand, secoundOperend);
					break;
				case "*":
					result = calci.mul(firstOperand, secoundOperend);
					break;
				case "/":
					result = calci.div(firstOperand, secoundOperend);
					break;
			}
			display.setText(formatResult(result));

			firstOperand = result;
			operator = null;
			startNewNumber = true; 

		}
		catch(NumberFormatException ex){
			JOptionPane.showMessageDialog(null,"Invalid Number");
		}
		catch(ArithmeticException ex){
			 JOptionPane.showMessageDialog(null,ex.getMessage());
			 clearAll();
		}
		
	}
}
