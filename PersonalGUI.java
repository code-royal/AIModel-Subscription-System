import javax.swing.*;
import java.awt.*;
/**
 * Write a description of class PersonalGUI here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PersonalGUI extends JFrame
{
    private JTextField modelNameTxt, priceTxt, paramsTxt, contextWinTxt, tokensCountTxt;
    private JButton addPersonalPlanBtn;
    
    private SubscriptionGUI mainGUI;
    
    //colors
    private Color dark = new Color(8, 80, 65);
    private Color teal = new Color(15, 110, 86);
    private Color mid = new Color(29, 158, 117);
    private Color mint = new Color(225, 245, 238);
    
    public PersonalGUI(SubscriptionGUI mainGUI){
        this.mainGUI = mainGUI;
        setTitle("AI Model Subscription Application");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(dark);
        JLabel titleLabel = new JLabel("Personal Plan Details");
        titlePanel.add(titleLabel);
        titleLabel.setForeground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        modelNameTxt = new JTextField(15);
        priceTxt = new JTextField(15);
        paramsTxt = new JTextField(15);
        contextWinTxt = new JTextField(15);
        tokensCountTxt = new JTextField(15);
        addPersonalPlanBtn = new JButton("Add Personal Plan");
        addPersonalPlanBtn.setForeground(mint);
        addPersonalPlanBtn.setBackground(teal);
        
        addPersonalPlanBtn.addActionListener(e->{
            try{
                addPersonalPlan();
            }
            catch(InvalidInputException ec){
                JOptionPane.showMessageDialog(this, ec.getMessage(), "Error Message", JOptionPane.ERROR_MESSAGE);
            }
            catch(NumberFormatException eb){
                JOptionPane.showMessageDialog(this, "Numeric input cannot be alphabet", "Error Message", JOptionPane.ERROR_MESSAGE);
            }
            catch(IllegalArgumentException ea){
                JOptionPane.showMessageDialog(this, ea.getMessage(), "Error Message", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridx=0; gbc.gridy=0;
        formPanel.add(new JLabel("Model Name:"), gbc);
        gbc.gridx=1;
        formPanel.add(modelNameTxt, gbc);
        gbc.gridx=0; gbc.gridy=1;
        formPanel.add(new JLabel("Price:"), gbc);
        gbc.gridx=1;
        formPanel.add(priceTxt, gbc);
        gbc.gridx=0; gbc.gridy=2;
        formPanel.add(new JLabel("Parameter Count:"), gbc);
        gbc.gridx=1;
        formPanel.add(paramsTxt, gbc);
        gbc.gridx=0; gbc.gridy=3;
        formPanel.add(new JLabel("Context Window:"), gbc);
        gbc.gridx=1;
        formPanel.add(contextWinTxt, gbc);
        gbc.gridx=0; gbc.gridy=4;
        formPanel.add(new JLabel("Tokens Count:"), gbc);
        gbc.gridx=1;
        formPanel.add(tokensCountTxt, gbc);
        gbc.gridx=1; gbc.gridy=5;
        formPanel.add(addPersonalPlanBtn, gbc);
        
        add(titlePanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        
        pack();    
    }
    
    public void addPersonalPlan(){
        String modelName = modelNameTxt.getText().trim();
        
        if(modelName == null || modelName.isEmpty()){
            throw new IllegalArgumentException("Model name cannot be empty.");
        }

        
        String priceText = priceTxt.getText().trim();
        double price = Double.parseDouble(priceText);
        
        for(char ch : priceText.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(priceText) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
        
        if(price<0){
            throw new InvalidInputException("Price cannot be negative.");
        }
        
        String paramsText = paramsTxt.getText().trim();
        int params = Integer.parseInt(paramsText);
        
        for(char ch : paramsText.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(paramsText) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
        
        if(params<0){
            throw new InvalidInputException("Parameter count cannot be negative.");
        }
        
        String winText = contextWinTxt.getText().trim();
        int contextWindow = Integer.parseInt(winText);
        
        for(char ch : winText.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(winText) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
        
        if(contextWindow<0){
            throw new InvalidInputException("Context window size cannot be negative.");
        }
        
        String tokenText = tokensCountTxt.getText().trim();
        int tokensCount = Integer.parseInt(tokenText);
        
        for(char ch : tokenText.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(tokenText) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
        
        if(tokensCount<0){
            throw new InvalidInputException("Tokens count cannot be negative.");
        }
        
        AIModel plan = new PersonalPlan(modelName, price, params, contextWindow, tokensCount);
        mainGUI.getPlans().add(plan);
        mainGUI.updatePlanCounts();
        JOptionPane.showMessageDialog(this, "Personal plan added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
    }
    
    public void clearForm(){
        modelNameTxt.setText("");
        priceTxt.setText("");
        paramsTxt.setText("");
        contextWinTxt.setText("");
        tokensCountTxt.setText("");
    }
}