import javax.swing.*;
import java.awt.event.*;
import java.awt.GridLayout;
class CalculatorGUI  implements ActionListener
{

	private JTextField num1, num2, result;
    private JButton addbtn, subbtn, mulbtn, divbtn, clearbtn;
    private Calculator calci;


	public CalculatorGUI(){
		calci = new Calculator();
		//System.out.println("This is Calculator GUI Method");
		JFrame frame = new JFrame("MY CALCULATOR");
		 
		frame.setSize(200,400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel panel = new JPanel(); 
		
		//Add Text field
		 num1 = new JTextField(10);
		 num2 = new JTextField(10);
		 result = new JTextField(20);
		result.setEditable(false);

		//Add button for the Calculator
		  addbtn = new JButton("Add");
		  subbtn = new JButton("sub");
		  mulbtn = new JButton("mul");
		  divbtn = new JButton("div");
		  clearbtn = new JButton("Clear");
											
		//Add button and texfield to the panel
		panel.add(new JLabel("Num 1:"));
		panel.add(num1);

		panel.add(new JLabel("Num 2 :"));
		panel.add(num2);

		panel.add(new JLabel("Result :"));
		panel.add(result);

		panel.add(addbtn);
		panel.add(subbtn);
		panel.add(mulbtn);
		panel.add(divbtn);
		panel.add(clearbtn);

		addbtn.addActionListener(this);
		subbtn.addActionListener(this);
		mulbtn.addActionListener(this);
		divbtn.addActionListener(this);
		clearbtn.addActionListener(this);

		frame.add(panel);

		frame.setVisible(true);
		
	}
	public void actionPerformed(ActionEvent e){
		try{
			double a = Double.parseDouble(num1.getText());
			double b = Double.parseDouble(num2.getText());

			if(e.getSource() == addbtn){
				result.setText(String.valueOf(calci.add(a,b)));
			}else if(e.getSource() == subbtn){
				result.setText(String.valueOf(calci.sub(a,b)));
			}else if(e.getSource() == mulbtn){
				result.setText(String.valueOf(calci.mul(a,b)));
			}else if(e.getSource() == divbtn){
				result.setText(String.valueOf(calci.div(a,b)));
			}else if(e.getSource() == clearbtn){
				num1.setText("");
				num2.setText("");
				result.setText("");
			}
		}catch(NumberFormatException ex){
			JOptionPane.showMessageDialog(null, "Please Enter the valid number");
		}catch(ArithmeticException ex){
			JOptionPane.showMessageDialog(null , ex.getMessage());
		}
	}
		
}