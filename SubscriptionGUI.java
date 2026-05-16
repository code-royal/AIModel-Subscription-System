import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.io.*;
import javax.swing.table.DefaultTableModel;

/**
 * Write a description of class SubscriptionGUI here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SubscriptionGUI extends JFrame{
    private ArrayList<AIModel> AIplans = new ArrayList<>(); //stores all plans added
    
    //textfields
    private JTextField indexTxt, enterPromptTxt, responseLengthTxt, tokenPurchaseTxt, memberNameTxt;
    
    //buttons
    private JButton enterPromptBtn, searchIndexBtn, tokensPurchaseBtn, addMemberBtn, removeMemberBtn, proceedBtn;
    
    //display textarea
    private JTextArea display;
    private JTable displayTable;
    private DefaultTableModel tableModel;
    
    private JPanel titlePanel, displayHeaderPanel, centerContainerPanel, welcomePanel;
    private JLabel planSelectionLabel, plansStored, personalPlansStored, proPlansStored;
    
    private boolean isPurpleTheme = false;
    
    private PersonalGUI personalGUI;
    private ProGUI proGUI;
    
    //colors
    private final Color dark = new Color(8, 80, 65);
    private final Color teal = new Color(15, 110, 86);
    private final Color mid = new Color(29, 158, 117);
    private final Color mint = new Color(225, 245, 238);
    private final Color gray = new Color(143, 144, 151);
    private final Color ice = new Color(240, 244, 250);
    
    public SubscriptionGUI(){
        //JFrame configuration
        setTitle("AI Model Subscription Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        
        titlePanel = new JPanel();
        titlePanel.setLayout(new FlowLayout(FlowLayout.LEFT,8,4));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
        titlePanel.setBackground(dark);
            JLabel titleLabel = new JLabel("AI MODEL SUBSCRIPTION");
            titleLabel.setFont(new Font("Arial",Font.BOLD,20));
            titleLabel.setForeground(Color.WHITE);
        
        titlePanel.add(titleLabel);
        
        centerContainerPanel = new JPanel(new BorderLayout());
        
        welcomePanel = welcomeScreen();
        JPanel mainPanel = mainScreen();
        
        centerContainerPanel.add(welcomePanel,BorderLayout.CENTER);
        
        add(titlePanel, BorderLayout.NORTH);
        add(centerContainerPanel, BorderLayout.CENTER);
        
        proceedBtn.addActionListener(e->{
            centerContainerPanel.removeAll();
            centerContainerPanel.add(mainPanel, BorderLayout.CENTER);
            
            centerContainerPanel.revalidate();
            centerContainerPanel.repaint();
            pack();
        });
        
        pack();
    }
    
    private JPanel welcomeScreen(){
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel welcomeCoverPanel = new JPanel();
        welcomeCoverPanel.setLayout(new BoxLayout(welcomeCoverPanel,BoxLayout.Y_AXIS));
        welcomeCoverPanel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        welcomeCoverPanel.setBackground(mid);
        
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(mid);
        welcomePanel.setLayout(new BoxLayout(welcomePanel,BoxLayout.Y_AXIS));
        
        JPanel topicPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topicPanel.setBackground(mid);
        JLabel topic = new JLabel("AI SUBSCRIPTION MANAGER");
        topic.setFont(new Font("Arial",Font.BOLD,14));
        topic.setForeground(Color.WHITE);
        topicPanel.add(topic);
        
        JPanel des1Panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        des1Panel.setBackground(mid);
        JLabel des1 = new JLabel("Manage your AI plans");
        des1.setFont(new Font("Arial",Font.BOLD,24));
        des1.setForeground(ice);
        des1Panel.add(des1);
        
        JPanel des2Panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        des2Panel.setBackground(mid);
        JLabel des2 = new JLabel("Register plans, track tokens and manage collaboration.");
        des2.setFont(new Font("Arial",Font.BOLD,12));
        des2.setForeground(ice);
        des2Panel.add(des2);
        
        JPanel proceedBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        proceedBtnPanel.setBackground(mid);
        proceedBtn = new JButton("Proceed");
        proceedBtn.setBackground(dark);
        proceedBtn.setForeground(Color.WHITE);
        proceedBtnPanel.add(proceedBtn);
        
        welcomePanel.add(topicPanel);
        welcomePanel.add(des1Panel);
        welcomePanel.add(des2Panel);
        welcomePanel.add(proceedBtnPanel);
        
        welcomeCoverPanel.add(welcomePanel);
        
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        statsPanel.setBackground(teal);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2,3,2,3);
        
        JPanel plansStoredPanel = new JPanel();
        plansStoredPanel.setBackground(mint);
        plansStoredPanel.setBorder(BorderFactory.createEmptyBorder(8,18,8,18));
        plansStoredPanel.setLayout(new BoxLayout(plansStoredPanel,BoxLayout.Y_AXIS));
        plansStored = new JLabel("0");
        plansStored.setBorder(BorderFactory.createEmptyBorder(0,28,0,0));
        JLabel plansStoredLabel = new JLabel("Plans stored");
        
        plansStoredPanel.add(plansStored);
        plansStoredPanel.add(plansStoredLabel);
        
        JPanel personalplansStoredPanel = new JPanel();
        personalplansStoredPanel.setBackground(mint);
        personalplansStoredPanel.setBorder(BorderFactory.createEmptyBorder(8,11,8,11));
        personalplansStoredPanel.setLayout(new BoxLayout(personalplansStoredPanel,BoxLayout.Y_AXIS));
        personalPlansStored = new JLabel("0");
        personalPlansStored.setBorder(BorderFactory.createEmptyBorder(0,36,0,0));
        JLabel personalplansStoredLabel = new JLabel("Personal Plans");
        
        personalplansStoredPanel.add(personalPlansStored);
        personalplansStoredPanel.add(personalplansStoredLabel);
        
        JPanel proplansStoredPanel = new JPanel();
        proplansStoredPanel.setBackground(mint);
        proplansStoredPanel.setBorder(BorderFactory.createEmptyBorder(8,26,8,26));
        proplansStoredPanel.setLayout(new BoxLayout(proplansStoredPanel,BoxLayout.Y_AXIS));
        proPlansStored = new JLabel("0");
        proPlansStored.setBorder(BorderFactory.createEmptyBorder(0,24,0,0));
        JLabel proplansStoredLabel = new JLabel("Pro Plans");
        
        proplansStoredPanel.add(proPlansStored);
        proplansStoredPanel.add(proplansStoredLabel);
        
        gbc.gridx=0; gbc.gridy=0;
        statsPanel.add(plansStoredPanel,gbc);
        gbc.gridx=0; gbc.gridy=1;
        statsPanel.add(personalplansStoredPanel,gbc);
        gbc.gridx=0; gbc.gridy=2;
        statsPanel.add(proplansStoredPanel,gbc);
        
        panel.add(welcomeCoverPanel,BorderLayout.CENTER);
        panel.add(statsPanel,BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel mainScreen(){
        JPanel panel = new JPanel(new BorderLayout());
        
        //sidebar menu Configuration
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
        menuPanel.setBackground(Color.WHITE);
        String[] menuButtons = {"Go to Home Page","Display All","View Personal Plans","View Pro Plans","Clear Display","Check Plan Type","Save to File","Load from File"};
        for(String btn : menuButtons){
            JButton menuBtn = new JButton(btn);
            menuBtn.setBackground(gray);
            menuBtn.setForeground(ice);
            menuBtn.addActionListener(e->{handleMenuBtns(btn);});
            menuBtn.setMaximumSize(new Dimension(140,30));
            menuPanel.add(menuBtn);
            menuPanel.add(Box.createVerticalStrut(5));
        }
        menuPanel.add(Box.createVerticalGlue());
        
        //center panel configuration
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
        
            JPanel plansSelectionPanel = new JPanel();
            plansSelectionPanel.setLayout(new FlowLayout(FlowLayout.LEFT,16,4));
            plansSelectionPanel.setBorder(BorderFactory.createEmptyBorder(4,4,4,4));
                planSelectionLabel = new JLabel("Choose a plan");
                planSelectionLabel.setFont(new Font("Arial",Font.BOLD,16));
                planSelectionLabel.setForeground(dark);
            plansSelectionPanel.add(planSelectionLabel);
            String[] buttons = {"Personal Plan","Pro Plan"};
            for(String btn : buttons){
                JButton planBtn = new JButton(btn);
                planBtn.addActionListener(e->{
                    handleAddBtn(btn);
                });
                planBtn.setForeground(Color.BLACK);
                planBtn.setBackground(ice);
                planBtn.setPreferredSize(new Dimension(120,30));
                plansSelectionPanel.add(planBtn);
            }
        
            JPanel row= new JPanel();
            row.setLayout(new FlowLayout(FlowLayout.LEFT,30,2));
       
                JPanel promptEntryPanel= new JPanel();
                promptEntryPanel.setLayout(new BoxLayout(promptEntryPanel, BoxLayout.Y_AXIS));
       
                    JPanel indexPanel= new JPanel();
                    indexPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                        JLabel indexLabel= new JLabel("Index:");
                        indexTxt = new JTextField(20);
       
                    indexPanel.add(indexLabel);
                    indexPanel.add(indexTxt);
       
                    JPanel enterPromptTitlePanel= new JPanel();
                    enterPromptTitlePanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                        JLabel enterPromptTitle= new JLabel("Enter prompt:");
       
                    enterPromptTitlePanel.add(enterPromptTitle);
       
                    enterPromptTxt = new JTextField(20);
       
                    JPanel responseLengthPanel= new JPanel();
                    responseLengthPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                        JLabel responseLengthTitle= new JLabel("Response Length:");
                    responseLengthTxt = new JTextField(14);
       
                    responseLengthPanel.add(responseLengthTitle);
                    responseLengthPanel.add(responseLengthTxt);
       
                    JPanel enterPromptBtnPanel= new JPanel();
                    enterPromptBtnPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                        enterPromptBtn = new JButton("Enter Prompt");
                        enterPromptBtn.setForeground(mint);
                        enterPromptBtn.setBackground(teal);
                        enterPromptBtn.setMaximumSize(new Dimension(120,30));
       
                    enterPromptBtnPanel.add(enterPromptBtn);
       
                    enterPromptBtn.addActionListener(e->{
                        try {
                            enterPrompt();
                            enterPromptTxt.setText("");
                            responseLengthTxt.setText("");
                        }
                        catch (InvalidInputException ec) {
                            JOptionPane.showMessageDialog(this, ec.getMessage(), "Error Message", JOptionPane.ERROR_MESSAGE);
                        }
                        catch (NumberFormatException eb) {
                            JOptionPane.showMessageDialog(this, "Numeric input cannot be alphabet", "Error Message", JOptionPane.ERROR_MESSAGE);
                        }
                        catch (IllegalArgumentException ea) {
                            JOptionPane.showMessageDialog(this, ea.getMessage(), "Error Message", JOptionPane.ERROR_MESSAGE);
                        }
                    });
       
                promptEntryPanel.add(indexPanel);
                promptEntryPanel.add(enterPromptTitlePanel);
                promptEntryPanel.add(enterPromptTxt);
                promptEntryPanel.add(responseLengthPanel);
                promptEntryPanel.add(enterPromptBtnPanel);
       
                JPanel operationPanel= new JPanel();
                    operationPanel.setLayout(new BoxLayout(operationPanel, BoxLayout.Y_AXIS));
                    JPanel operationTitlePanel= new JPanel();
                    operationTitlePanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                        JLabel operationTitle= new JLabel("Plan Configuration");
       
                    operationTitlePanel.add(operationTitle);
       
                    JPanel planSearchBtnPanel = new JPanel();
                    planSearchBtnPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                    searchIndexBtn = new JButton("Search Index");
                    searchIndexBtn.setForeground(mint);
                    searchIndexBtn.setBackground(teal);
       
                    JPanel personalOperationPanel = createPersonalOperation(); //stores JPanel returned by createPersonalOperation method
                    JPanel proOperationPanel= createProOperation(); //stores JPanel returned by createProOperation method
                    proOperationPanel.setVisible(false); //sets proOperationPanel invisible
       
                    searchIndexBtn.addActionListener(e->{
                        int index = getIndex();
                        if(index != -1){
                        AIModel p = AIplans.get(index);
                        if(p instanceof PersonalPlan){ //if plan of entered index is personal plan, personalOperation panel is displyed
                            personalOperationPanel.setVisible(true);
                            proOperationPanel.setVisible(false);
                        }
                        else if(p instanceof ProPlan){ //if plan of entered index is pro plan, proOperation panel is displayed
                            proOperationPanel.setVisible(true);
                            personalOperationPanel.setVisible(false);
                        }
                        operationPanel.revalidate(); //recalculates the layout
                        operationPanel.repaint(); //redraws with new color
                        pack();
                        }
                    });
       
                    planSearchBtnPanel.add(searchIndexBtn);
       
                operationPanel.add(operationTitlePanel);
                operationPanel.add(planSearchBtnPanel);
                operationPanel.add(personalOperationPanel);
                operationPanel.add(proOperationPanel);
       
            row.add(promptEntryPanel);
            row.add(operationPanel);
        
        centerPanel.add(plansSelectionPanel);
        centerPanel.add(row);
        
        JPanel displayPanel = new JPanel();
        displayPanel.setLayout(new BoxLayout(displayPanel,BoxLayout.Y_AXIS));
            displayHeaderPanel = new JPanel();
            displayHeaderPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,0));
            displayHeaderPanel.setBackground(mid);
       
                JLabel displayLabel = new JLabel("Display");
                displayLabel.setFont(new Font("",Font.BOLD,18));
                displayLabel.setForeground(Color.WHITE);
       
            displayHeaderPanel.add(displayLabel);
       
            String[] columns = {"Index","Plan Type","Model Name","Price","Parameters","Context Window","Available Resources"};
            tableModel = new DefaultTableModel(columns, 0);
            displayTable = new JTable(tableModel);
            displayTable.setRowHeight(25);
            displayTable.setFillsViewportHeight(true);

            JScrollPane scroll = new JScrollPane(displayTable);
            scroll.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS
            );

        displayPanel.add(displayHeaderPanel);
        displayPanel.add(scroll);
        
        panel.add(menuPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(displayPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    public void handleAddBtn(String btn){
        switch(btn){
            case "Personal Plan" ->{
                if (personalGUI == null || !personalGUI.isDisplayable()) { //if personalGUI window is not open
                    personalGUI = new PersonalGUI(this);
                    personalGUI.setVisible(true);
                } 
                else { //if personalGUI window is already open
                    personalGUI.toFront(); //brings the window to front
                    personalGUI.requestFocus(); //changes focus to personalGUI window from SubscriptionGUI window
                }
            }
            case "Pro Plan" ->{
                if (proGUI == null || !proGUI.isDisplayable()) { //if proGUI window is not open
                    proGUI = new ProGUI(this);
                    proGUI.setVisible(true);
                } 
                else { //if proGUI window is already open
                    proGUI.toFront(); //brings the window to front
                    proGUI.requestFocus(); //changes focus to proGUI window from SubscriptionGUI window
                }
            }
        }
    }
    
    private void clearTable() {
        tableModel.setRowCount(0);
    }

    private void addPlanToTable(int index, AIModel plan) {
        String planType = "";
        String resources = "";
        if(plan instanceof PersonalPlan p) {
            planType = "Personal";
            resources = "Tokens: " + p.getTokensRemaining();
        }
        else if(plan instanceof ProPlan p) {
            planType = "Pro";
            resources = "Team Slots: " + p.getTeamSlots();
        }
        tableModel.addRow(new Object[]{
        index,
        planType,
        plan.getModelName(),
        plan.getPrice(),
        plan.getParams(),
        plan.getContextWindow(),
        resources
        });
    }
    
    //"Display All","Clear Display","Save to File","Load from File","Change Theme"
    public void handleMenuBtns(String btn){
        switch(btn){
            case "Go to Home Page" ->{
                centerContainerPanel.removeAll();
                centerContainerPanel.add(welcomePanel, BorderLayout.CENTER);
            
                centerContainerPanel.revalidate();
                centerContainerPanel.repaint();
                pack();
            }
            case "Display All" ->{
                if(AIplans == null || AIplans.isEmpty()){
                    JOptionPane.showMessageDialog(this,"Nothing to display!!","ERROR MESSAGE",JOptionPane.ERROR_MESSAGE); //if no plans are added to the arraylist
                }
                else{
                    clearTable();
                    for(int i = 0; i < AIplans.size(); i++){
                        addPlanToTable(i, AIplans.get(i));
                    }
                    JOptionPane.showMessageDialog(this,"Displayed Successfully","SUCCESS_MESSAGE",JOptionPane.PLAIN_MESSAGE);
                }
            }
            case "View Personal Plans" ->{
                if(AIplans == null || AIplans.isEmpty()){
                    JOptionPane.showMessageDialog(this,"Nothing to display!!","ERROR MESSAGE",JOptionPane.ERROR_MESSAGE); //if no plans are added to the arraylist
                }
                else{
                    boolean found = false;
                    clearTable();
                    for(int i = 0; i < AIplans.size(); i++){
                        if(AIplans.get(i) instanceof PersonalPlan p){
                            found = true;
                            addPlanToTable(i, p);
                        }
                    }
                    if(!found){
                        JOptionPane.showMessageDialog(this,"No Personal Plans found.","ERROR_MESSAGE",JOptionPane.ERROR_MESSAGE);
                    }
                    else{
                        JOptionPane.showMessageDialog(this,"Displayed Successfully","SUCCESS_MESSAGE",JOptionPane.PLAIN_MESSAGE);
                    }
                }
            }
            case "View Pro Plans" ->{
                if(AIplans == null || AIplans.isEmpty()){
                    JOptionPane.showMessageDialog(this,"Nothing to display!!","ERROR MESSAGE",JOptionPane.ERROR_MESSAGE); //if no plans are added to the arraylist
                }
                else{
                    boolean found = false;
                    clearTable();
                    for(int i = 0; i < AIplans.size(); i++){
                        if(AIplans.get(i) instanceof ProPlan p){
                            found = true;
                            addPlanToTable(i, p);
                        }
                    }
                    if(!found){
                        JOptionPane.showMessageDialog(this,"No Pro Plans found.","ERROR_MESSAGE",JOptionPane.ERROR_MESSAGE);
                    }
                    else{
                        JOptionPane.showMessageDialog(this,"Displayed Successfully","SUCCESS_MESSAGE",JOptionPane.PLAIN_MESSAGE);
                    }
                }
            }
            case "Clear Display" ->{
                if(tableModel.getRowCount() == 0){
                    JOptionPane.showMessageDialog(this,"Nothing to clear!!","ERROR MESSAGE",JOptionPane.ERROR_MESSAGE); //if display area is already clear
                }
                else{
                    clearTable();
                    JOptionPane.showMessageDialog(this,"Display cleared successfully","SUCCESS_MESSAGE",JOptionPane.PLAIN_MESSAGE);
                }
            }
            case "Check Plan Type" ->{
                int index = getIndex();
                if(index == -1) return;
                AIModel plan = AIplans.get(index);
                String Result = "";
                if(plan instanceof PersonalPlan p){ //if plan of entered index is a personal plan
                    Result = p.getPlanType();
                    JOptionPane.showMessageDialog(this,Result);
                }
                else if(plan instanceof ProPlan p){ //if plan of entered index is a pro plan
                    Result = p.getPlanType();
                   JOptionPane.showMessageDialog(this,Result);
                }
            }
            case "Save to File" ->{
                File file = new File("plans.txt");
                if(AIplans.size() == 0){
                    JOptionPane.showMessageDialog(this, "Nothing to export"); // if there is no plans added to the arraylist
                }
                else{
                    try(FileWriter writer = new FileWriter(file)){
                        for(AIModel plan : AIplans){
                            if(plan instanceof PersonalPlan p){
                                writer.write("Personal Plan," + p.getModelName() + "," + p.getPrice() + "," + p.getParams() + "," + p.getContextWindow() + "," + p.getTokensRemaining() + "\n");
                            }
                            else if(plan instanceof ProPlan p){
                                writer.write("Pro Plan," + p.getModelName() + "," + p.getPrice() + "," + p.getParams() + "," + p.getContextWindow() + "," + p.getTeamSlots() + "\n");
                            }
                        }
                        JOptionPane.showMessageDialog(this, "Saved successfully.");
                    }
                    catch(IOException e){
                        JOptionPane.showMessageDialog(this, "File not Found");
                    }
                }
            }
            case "Load from File" ->{
                try(BufferedReader br = new BufferedReader(new FileReader("plans.txt"))){
                    AIplans.clear();
                    String line;
                    while((line = br.readLine()) != null){
                        String[] d = line.split(",");
                        if(d[0].equals("Personal Plan")){
                            AIplans.add(new PersonalPlan(d[1], Double.parseDouble(d[2]), Integer.parseInt(d[3]), Integer.parseInt(d[4]), Integer.parseInt(d[5])));
                        }
                        else{
                            AIplans.add(new ProPlan(d[1], Double.parseDouble(d[2]), Integer.parseInt(d[3]), Integer.parseInt(d[4]), Integer.parseInt(d[5])));
                        }
                    }
                    if(AIplans == null || AIplans.isEmpty()){
                        JOptionPane.showMessageDialog(this,"Nothing to load!!","ERROR MESSAGE",JOptionPane.ERROR_MESSAGE); //if no plans are there in txt file to import
                    }
                    else{
                        clearTable();
                        for(int i = 0; i < AIplans.size(); i++){
                            addPlanToTable(i, AIplans.get(i));
                        }
                        updatePlanCounts();
                        JOptionPane.showMessageDialog(this,"Loaded Successfully","SUCCESS_MESSAGE",JOptionPane.PLAIN_MESSAGE);
                    }
                }
                catch(FileNotFoundException e){
                    JOptionPane.showMessageDialog(this, "File not Found");
                }
                catch(Exception e){
                    JOptionPane.showMessageDialog(this, "Invalid file format");
                }
            }
        }
    }
    
    private JPanel createPersonalOperation(){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
       
            JPanel titlePanel = new JPanel();
            titlePanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                JLabel title = new JLabel("Purchase Tokens:");
            titlePanel.add(title);
       
            JPanel inputPanel = new JPanel();
            inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                JLabel inputTitle = new JLabel("No. of tokens:");
                tokenPurchaseTxt = new JTextField(10);
       
            inputPanel.add(inputTitle);
            inputPanel.add(tokenPurchaseTxt);
       
            JPanel purhcaseBtnPanel = new JPanel();
            purhcaseBtnPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                tokensPurchaseBtn = new JButton("Purchase");
                tokensPurchaseBtn.setForeground(mint);
                tokensPurchaseBtn.setBackground(teal);
       
            purhcaseBtnPanel.add(tokensPurchaseBtn);
       
        panel.add(titlePanel);
        panel.add(inputPanel);
        panel.add(purhcaseBtnPanel);
       
        tokensPurchaseBtn.addActionListener(e->{
            purchaseTokens();
            tokenPurchaseTxt.setText("");
        });
       
        return panel;
    }
    
    private JPanel createProOperation(){
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
       
            JPanel titlePanel = new JPanel();
            titlePanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                JLabel title = new JLabel("Team Management:");
            titlePanel.add(title);
       
            JPanel inputPanel = new JPanel();
            inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                JLabel inputTitle = new JLabel("Full Name:");
                memberNameTxt = new JTextField(10);
       
            inputPanel.add(inputTitle);
            inputPanel.add(memberNameTxt);
       
            JPanel addMemberBtnPanel = new JPanel();
            addMemberBtnPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                addMemberBtn = new JButton("Add Member");
                addMemberBtn.setForeground(mint);
                addMemberBtn.setBackground(teal);
       
            addMemberBtnPanel.add(addMemberBtn);
       
            JPanel removeMemberBtnPanel = new JPanel();
            removeMemberBtnPanel.setLayout(new FlowLayout(FlowLayout.LEFT,5,2));
                removeMemberBtn = new JButton("Remove Member");
                removeMemberBtn.setForeground(mint);
                removeMemberBtn.setBackground(teal);
       
            removeMemberBtnPanel.add(removeMemberBtn);
       
        panel.add(titlePanel);
        panel.add(inputPanel);
        panel.add(addMemberBtnPanel);
        panel.add(removeMemberBtnPanel);
       
        addMemberBtn.addActionListener(e->{
            addMember();
            memberNameTxt.setText("");
        });
       
        removeMemberBtn.addActionListener(e->{
            removeMember();
            memberNameTxt.setText("");
        });
       
        return panel;
    }
    
    private int getIndex()
    {
        int index = -1;

        try
        {
            index = Integer.parseInt(indexTxt.getText().trim());

            if(index < 0 || index >= AIplans.size())
            {
                JOptionPane.showMessageDialog(this, "Index out of range!");
                index = -1;
            }
        }
        catch(Exception ex)
        {
            if(indexTxt.getText().trim() == null || indexTxt.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "Index field cannot be empty.");
            }
        }

        return index;
    }
    
    public void enterPrompt(){
        String prompt_text = enterPromptTxt.getText().trim();
        if(prompt_text == null || prompt_text.isEmpty()){
            throw new IllegalArgumentException("Please fill prompt field.");
        }
       
        String responseLength_text = responseLengthTxt.getText().trim();
        int responseLength = Integer.parseInt(responseLength_text);
        for(char ch : responseLength_text.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(responseLength_text) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
       
        if(responseLength<0){
            throw new InvalidInputException("Parameter count cannot be negative.");
        }
       
        try{
            int index = getIndex();
            if(index == -1) return;
            AIModel plan = AIplans.get(index);
            String Result = "";
            if(plan instanceof PersonalPlan p){
                Result = p.enterPrompts(prompt_text, responseLength);
                JOptionPane.showMessageDialog(this, Result);
            }
            else if(plan instanceof ProPlan p){
                Result = p.enterPrompts(prompt_text, responseLength);
                JOptionPane.showMessageDialog(this, Result);
            }
        }
        catch(InvalidInputException ec){
                JOptionPane.showMessageDialog(this, ec.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        catch(NumberFormatException eb){
                JOptionPane.showMessageDialog(this, "Numeric input cannot be alphabet", "Error Message", JOptionPane.ERROR_MESSAGE);
            }
        catch(IllegalArgumentException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "ERROR MESSAGE", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void purchaseTokens(){
        String amountOfTokens_text = tokenPurchaseTxt.getText().trim();
        int amountOfTokens = Integer.parseInt(amountOfTokens_text);
       
        for(char ch : amountOfTokens_text.toCharArray()){
            if(!Character.isDigit(ch) && Integer.parseInt(amountOfTokens_text) > 0){
                throw new NumberFormatException("Numeric input cannot be in alphabet.");
            }
        }
       
        if(amountOfTokens<0){
            throw new InvalidInputException("No. of tokens cannot be negative.");
        }
       
        try{
            int index = getIndex();
            if (index == -1) return;
            AIModel plan = AIplans.get(index);
            String purchaseResult = "";
            if(plan instanceof PersonalPlan p){
            purchaseResult = p.purchaseTokens(amountOfTokens);
            }
            JOptionPane.showMessageDialog(this, purchaseResult, "Purchase Successful", JOptionPane.INFORMATION_MESSAGE);
            tokenPurchaseTxt.setText("");
        }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid positive number!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        catch (InvalidInputException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred!","Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   
    public void addMember(){
        String member_name = memberNameTxt.getText().trim();
       
        try{
            int index = getIndex();
            AIModel plan = AIplans.get(index);
            String Result = "";
            if(plan instanceof ProPlan p){
                Result = p.addTeamMembers(member_name);
            }
            JOptionPane.showMessageDialog(this, Result, "Added Successful", JOptionPane.INFORMATION_MESSAGE);
            memberNameTxt.setText("");
        }
        catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred!","Error", JOptionPane.ERROR_MESSAGE);
        }
    }
   
    public void removeMember(){
        String member_name = memberNameTxt.getText().trim();
       
        try{
            int index = getIndex();
            AIModel plan = AIplans.get(index);
            String Result = "";
            if(plan instanceof ProPlan p){
                Result = p.removeTeamMembers(member_name);
            }
            JOptionPane.showMessageDialog(this, Result, "Removed Successful", JOptionPane.INFORMATION_MESSAGE);
            memberNameTxt.setText("");
        }
        catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An unexpected error occurred!","Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public ArrayList<AIModel> getPlans(){
        return AIplans;
    }
    
    public void updatePlanCounts(){
        int total = AIplans.size();
        int personal = 0;
        int pro = 0;
        
        for(AIModel plan : AIplans){
            if(plan instanceof PersonalPlan){
                personal++;
            }
            else if(plan instanceof ProPlan){
                pro++;
            }
        }
        
        plansStored.setText(String.valueOf(total));
        personalPlansStored.setText(String.valueOf(personal));
        proPlansStored.setText(String.valueOf(pro));
    }
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
           SubscriptionGUI gui = new SubscriptionGUI();
           gui.setVisible(true);
        });
    }
}