public class PersonalPlan extends AIModel
{
    //atrribute for personal plan
    private int tokensRemaining;
    
    //constructor
    public PersonalPlan(String modelName, double price, int tokens, int contextWindow, int tokensRemaining)
    {
        super(modelName, price, tokens, contextWindow); 
        this.tokensRemaining = tokensRemaining;
    }
    
    //setters and getters methods
    public int getTokensRemaining()
    { 
        return this.tokensRemaining;
    }
    
    //prompts purchase method
    public String purchaseTokens(int extraTokens)
    {
        if(extraTokens <= 0 )
        {
            return "Error: Enter a positive value or upgrade to Pro Plan!!"; //if prompts to be purchased is zero or negative
        }
        else
        {
            this.tokensRemaining += extraTokens; //adds purchased prompts to the remaining prompts
            return "Purchased " + extraTokens + " prompts. New quota: " + this.tokensRemaining; //returns new quota in a proper formatted way
        }
    }
    
    //enter prompt method
    public String enterPrompts(String promptText, int expectedOutputTokens){
        int totalTokens = calculateTotalToken(promptText, expectedOutputTokens);
        if (this.tokensRemaining > 0) {
            tokensRemaining = tokensRemaining - totalTokens;
            return "Prompt submitted. Tokens used: " + totalTokens + ". Prompts remaining: " + tokensRemaining;
        } 
        else {
        return "Monthly prompt quota reached. Please purchase more or upgrade to Pro Plan.";
        }
    }
    
    //plan type method
    public String getPlanType(){
        return "Personal Plan";
    }
    
    //returns complete details of personal plan
    @Override
    public String display()
    {
        return String.format("Model Name: %s\tPrice: %.2f Nrs\tParameters: %dB\tContext Window Size: %dK\tTokens Remaining: %d", super.getModelName(), super.getPrice(), super.getParams(), super.getContextWindow(),getTokensRemaining());
    }
}