package eventDriven;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import ooppack.BankAccount;
import ooppack.KidsAccount;
import procedural.BankOperations;
import javax.swing.JOptionPane;
import javax.swing.JCheckBox;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class EventDrivenPart {
private static BankAccount[] accounts = new BankAccount[3];
private static BankAccount account;

	public static void main(String[] args) {
BankAccount.welcome();
BankAccount masaAccount = new BankAccount("Masa", 1000);
BankAccount ahmedAccount = new BankAccount("Ahmed", 2000);
BankAccount daliaAccount = new BankAccount("Dalia", 3000);
accounts[0] = masaAccount;
accounts[1] = ahmedAccount;
accounts[2] = daliaAccount;

JFrame frame = new JFrame("Masa's Bank");
frame.setSize(500, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setLayout(null);

JCheckBox checkBox = new JCheckBox("I am not a robot");
checkBox.setBounds(20, 20, 200, 25);
frame.add(checkBox);

JLabel nameLabel = new JLabel("Enter your name:");
nameLabel.setBounds(20, 60, 120, 25);
nameLabel.setEnabled(false);
frame.add(nameLabel);

JTextField nameField = new JTextField();
nameField.setBounds(150, 60, 200, 25);
nameField.setEnabled(false);
frame.add(nameField);

JLabel depositLabel = new JLabel("Enter initial deposit:");
depositLabel.setBounds(20, 100, 120, 25);
depositLabel.setEnabled(false); 
frame.add(depositLabel);

JTextField depositField = new JTextField();
depositField.setBounds(150, 100, 200, 25);
depositField.setEnabled(false); 
frame.add(depositField);

JButton createButton = new JButton("Create Account");
createButton.setBounds(20, 140, 150, 25);
createButton.setEnabled(false);
frame.add(createButton);

JLabel balanceLabel = new JLabel("Current Balance: $0.0");
balanceLabel.setBounds(20, 180, 200, 25);
frame.add(balanceLabel);

JLabel amountLabel = new JLabel("Amount:");
amountLabel.setBounds(20, 220, 100, 25);
frame.add(amountLabel);

JTextField amountField = new JTextField();
amountField.setBounds(100, 220, 200, 25);
frame.add(amountField);

JButton depositButton = new JButton("Deposit");
depositButton.setBounds(20, 260, 150, 25);
depositButton.setEnabled(false);
frame.add(depositButton);

JButton withdrawButton = new JButton("Withdraw");
withdrawButton.setBounds(200, 260, 150, 25);
withdrawButton.setEnabled(false);
frame.add(withdrawButton);

checkBox.addActionListener(new ActionListener() {
			@Override
public void actionPerformed(ActionEvent e) {
boolean isHuman = checkBox.isSelected();
nameLabel.setEnabled(isHuman);
nameField.setEnabled(isHuman);
depositLabel.setEnabled(isHuman);
depositField.setEnabled(isHuman);
createButton.setEnabled(isHuman); // if human we can use these
depositButton.setEnabled(isHuman);
withdrawButton.setEnabled(isHuman);
if (isHuman) {
JOptionPane.showMessageDialog(frame, "Good, because we don't trust AI.");
}
			}
		});

createButton.addActionListener(new ActionListener() {
			@Override
public void actionPerformed(ActionEvent e) {
String name = nameField.getText();
String depositText = depositField.getText();
double initialDeposit = Double.parseDouble(depositText);

KidsAccount kidAccount = new KidsAccount();
balanceLabel.setText("Kid's Balance: $" + kidAccount.getBalance());
JOptionPane.showMessageDialog(frame,"A kid's account is created with the default name 'Kid' and balance $10.");

account = new BankAccount(name, initialDeposit); // Corrected: use class-level account variable
balanceLabel.setText("Current Balance: $" + account.getBalance());

BankAccount foundAccount = BankOperations.findAccountByName(accounts, name); // for the linear search
if (foundAccount != null) {
// Account that uses the bank a lot (Masa, Dalia, Ahmed)
JOptionPane.showMessageDialog(frame, "Hello our beloved customer!");
				}
			}
		});
// Move these listeners out of createButton's listener
depositButton.addActionListener(new ActionListener() {
		@Override
public void actionPerformed(ActionEvent e) {
double amount = Double.parseDouble(amountField.getText()); // string to double
account.deposit(amount);
balanceLabel.setText("Current Balance: $" + account.getBalance());
JOptionPane.showMessageDialog(frame, "Deposited $" + amount);
			}
		});

withdrawButton.addActionListener(new ActionListener() {
			@Override
public void actionPerformed(ActionEvent e) {
String amountText = amountField.getText(); // returns string
double amount = Double.parseDouble(amountText); // change string to double

boolean withdrawalSuccessful = account.withdraw(amount); // calling the withdraw function that returns a
																			// boolean and performing it on the account
if (withdrawalSuccessful) {
balanceLabel.setText("Current Balance: $" + account.getBalance());
JOptionPane.showMessageDialog(frame, "Withdrew $" + amount);
				} else {
JOptionPane.showMessageDialog(frame, "This is not allowed"); // if the amount you want to withdraw
																					// is more than balance
				}
			}
		});

nameField.addKeyListener(new KeyListener() {
			@Override
public void keyTyped(KeyEvent e) {
System.out.println("Key typed: " + nameField.getText());
			}

			@Override
public void keyReleased(KeyEvent e) {
System.out.println("Key released: " + nameField.getText());
			}

			@Override
public void keyPressed(KeyEvent e) {
System.out.println("Key pressed: " + nameField.getText());
			}
		});

createButton.addMouseListener(new MouseListener() {
			@Override
public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
			}

			@Override
public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
			}

			@Override
public void mouseExited(MouseEvent e) {
System.out.println("mouse exited button area");
			}

			@Override
public void mouseEntered(MouseEvent e) {
System.out.println("mouse entered button area");
			}

			@Override
public void mouseClicked(MouseEvent e) {
				// TODO Auto-generated method stub
			}
		});

createButton.addMouseMotionListener(new MouseMotionListener() {
			@Override
public void mouseMoved(MouseEvent e) {
System.out.println("mouse moved at x: " + e.getX());
			}

			@Override
public void mouseDragged(MouseEvent e) {
System.out.println("mouse dragged at x: " + e.getX());
			}
		});

frame.setVisible(true);
	}
}
