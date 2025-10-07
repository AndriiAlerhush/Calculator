package ro.usv.calculator.ui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

import com.formdev.flatlaf.FlatDarkLaf;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class CalculatorUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UIManager.setLookAndFeel(new FlatDarkLaf());
					CalculatorUI calculator = new CalculatorUI();
					calculator.setLocationRelativeTo(null);
					calculator.setVisible(true);
				} 
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CalculatorUI() {		
//		setBounds(100, 100, 450, 300);
		setSize(290, 435);
		setTitle("Calculator");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblResult = new JLabel("0");
		lblResult.setHorizontalAlignment(SwingConstants.RIGHT);
		lblResult.setFont(new Font("Lucida Grande", Font.PLAIN, 20));
		lblResult.setBounds(25, 25, 240, 30);
		contentPane.add(lblResult);
		
		ActionListener listener = new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        String value = e.getActionCommand();
		        addToResult(lblResult, value);
		    }
		};
		
		JButton btnBackspace = new JButton("⌫");
		btnBackspace.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	backspace(lblResult);
		    }
		});
		btnBackspace.setForeground(new Color(204, 0, 0));
		btnBackspace.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnBackspace.setBounds(25, 80, 45, 45);
		contentPane.add(btnBackspace);
		
		JButton btnClear = new JButton("С");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblResult.setText("0");
			}
		});
		btnClear.setForeground(new Color(204, 0, 0));
		btnClear.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnClear.setBounds(90, 80, 45, 45);
		contentPane.add(btnClear);
		
		JButton btnOne = new JButton("1");
		btnOne.addActionListener(listener);
		btnOne.setBounds(25, 145, 45, 45);
		contentPane.add(btnOne);
		
		JButton btnTwo = new JButton("2");
		btnTwo.addActionListener(listener);
		btnTwo.setBounds(90, 145, 45, 45);
		contentPane.add(btnTwo);
		
		JButton btnThree = new JButton("3");
		btnThree.addActionListener(listener);
		btnThree.setBounds(155, 145, 45, 45);
		contentPane.add(btnThree);
		
		JButton btnFour = new JButton("4");
		btnFour.addActionListener(listener);
		btnFour.setBounds(25, 210, 45, 45);
		contentPane.add(btnFour);
		
		JButton btnFive = new JButton("5");
		btnFive.addActionListener(listener);
		btnFive.setBounds(92, 210, 45, 45);
		contentPane.add(btnFive);
		
		JButton btnSix = new JButton("6");
		btnSix.addActionListener(listener);
		btnSix.setBounds(155, 210, 45, 45);
		contentPane.add(btnSix);
		
		JButton btnSeven = new JButton("7");
		btnSeven.addActionListener(listener);
		btnSeven.setBounds(25, 275, 45, 45);
		contentPane.add(btnSeven);
		
		JButton btnEight = new JButton("8");
		btnEight.addActionListener(listener);
		btnEight.setBounds(90, 275, 45, 45);
		contentPane.add(btnEight);
		
		JButton btnNine = new JButton("9");
		btnNine.addActionListener(listener);
		btnNine.setBounds(155, 275, 45, 45);
		contentPane.add(btnNine);
		
		JButton btnZero = new JButton("0");
		btnZero.addActionListener(listener);
		btnZero.setBounds(90, 340, 45, 45);
		contentPane.add(btnZero);
		
		JButton btnPercent = new JButton("%");
		btnPercent.addActionListener(listener);
		btnPercent.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnPercent.setBounds(155, 80, 45, 45);
		contentPane.add(btnPercent);
		
		JButton btnOpposite = new JButton("+-");
		btnOpposite.addActionListener(e -> toggleSign(lblResult));
		btnOpposite.setBounds(25, 340, 45, 45);
		contentPane.add(btnOpposite);
		
		JButton btnComma = new JButton(",");
		btnComma.addActionListener(listener);
		btnComma.setBounds(155, 340, 45, 45);
		contentPane.add(btnComma);
		
		JButton btnMinus = new JButton("-");
		btnMinus.addActionListener(listener);
		btnMinus.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnMinus.setForeground(new Color(255, 153, 51));
		btnMinus.setBounds(220, 210, 45, 45);
		contentPane.add(btnMinus);
		
		JButton btnPlus = new JButton("+");
		btnPlus.addActionListener(listener);
		btnPlus.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnPlus.setForeground(new Color(255, 153, 51));
		btnPlus.setBounds(220, 275, 45, 45);
		contentPane.add(btnPlus);
		
		JButton btnDivision = new JButton("/");
		btnDivision.addActionListener(listener);
		btnDivision.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnDivision.setForeground(new Color(255, 153, 51));
		btnDivision.setBounds(220, 80, 45, 45);
		contentPane.add(btnDivision);
		
		JButton btnEqual = new JButton("=");
		btnEqual.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	equal(lblResult);
		    }
		});
		
		btnEqual.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnEqual.setForeground(new Color(255, 153, 51));
		btnEqual.setBounds(220, 340, 45, 45);
		contentPane.add(btnEqual);
		
		JButton btnMultiply = new JButton("x");
		btnMultiply.addActionListener(listener);
		btnMultiply.setFont(new Font("Lucida Grande", Font.BOLD, 13));
		btnMultiply.setForeground(new Color(255, 153, 51));
		btnMultiply.setBounds(220, 145, 45, 45);
		contentPane.add(btnMultiply);
		
		keysBinding(lblResult);
	}
	
	private final String keys = "0123456789+-x*/,%=()";
	
	private void addToResult(JLabel result, String value) {
		if ( result.getText().equals("0") && ( Character.isDigit(value.charAt(0)) || value.equals("(") )
				|| result.getText().equals("Error") ) {
			result.setText(value);
		}
		else {
			result.setText(result.getText() + value);
		}
	}
	
	private void backspace(JLabel result) {
		if (result.getText().equals("0")) return;
		
		if (result.getText().length() == 1) {
			result.setText("0");
			return;
		}
		
		result.setText(result.getText().substring(0, result.getText().length() - 1));
	}
	
	private void equal(JLabel result) {
		try {
	        String expression = result.getText()
	            .replace("x", "*")
	            .replace(",", ".");
	        
	        expression = expression.replaceAll(
	        		"(\\d+(?:\\.\\d+)?)([\\+\\-])(\\d+(?:\\.\\d+)?)%",
	                "($1$2($1*$3/100))");
	        expression = expression.replaceAll("(\\d+(?:\\.\\d+)?)%", "($1/100)");
	        
	        Expression exp = new ExpressionBuilder(expression).build();
	        double res = exp.evaluate();

	        if (res == (int) res)
	            result.setText(String.valueOf((int) res));
	        else
	            result.setText(String.valueOf(res));
	    } 
        catch (Exception ex) {
	        result.setText("Error");
	    }
	}
	
	private void keysBinding(JLabel lblResult) {
		InputMap input = contentPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
	    ActionMap actions = contentPane.getActionMap();
	    
	    // Keys
	    for (char k : keys.toCharArray()) {
	        input.put(KeyStroke.getKeyStroke(k), "key_" + k);
	        actions.put("key_" + k, new AbstractAction() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	            	if (k == '=') {
	            		equal(lblResult);
	            		return;
	            	}
	            	
	                addToResult(lblResult, String.valueOf(k == '*' ? 'x' : k));
	            }
	        });
	    }

	    // Enter
	    input.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "enter");
	    actions.put("enter", new AbstractAction() {
	        public void actionPerformed(ActionEvent e) {
	            equal(lblResult);
	        }
	    });

	    // Backspace
	    input.put(KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0), "backspace");
	    actions.put("backspace", new AbstractAction() {
	        public void actionPerformed(ActionEvent e) {
	        	backspace(lblResult);
	        }
	    });

	    // Escape
	    input.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "escape");
	    actions.put("escape", new AbstractAction() {
	        public void actionPerformed(ActionEvent e) {
	            lblResult.setText("0");
	        }
	    });
	}
	
	private void toggleSign(JLabel result) {
	    String text = result.getText();

	    if (text.equals("0") || text.equals("Error"))
	        return;
	    
	    int lastOp = Math.max(
	        Math.max(text.lastIndexOf("+"), text.lastIndexOf("-")),
	        Math.max(text.lastIndexOf("x"), text.lastIndexOf("/"))
	    );

	    if (lastOp == -1) {
	        if (text.startsWith("-"))
	            result.setText(text.substring(1));
	        else
	            result.setText("-" + text);
	        return;
	    }

	    String before = text.substring(0, lastOp + 1);
	    String lastNum = text.substring(lastOp + 1);

	    if (lastNum.startsWith("(-"))
	        lastNum = lastNum.substring(2, lastNum.length() - 1);
	    else if (!lastNum.isEmpty())
	        lastNum = "(-" + lastNum + ")";

	    result.setText(before + lastNum);
	}
}

