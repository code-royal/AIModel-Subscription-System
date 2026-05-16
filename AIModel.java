public abstract class AIModel
{
    //common attributes for personal and pro plan both
    private String modelName;
    private double price;
    private int params;
    private int contextWindow;
    
    //constructor
    public AIModel(String modelName, double price, int params, int contextWindow)
    {
        this.modelName = modelName;
        this.price = price;
        this.params = params;
        this.contextWindow = contextWindow;
    }
    
    //getters methods for each attributes
    public String getModelName()
    {
        return this.modelName;
    }
    
    public double getPrice()
    {
        return this.price;
    }
    
    public int getParams()
    {
        return this.params;
    }
    
    public int getContextWindow()
    {
        return this.contextWindow;
    }
    
    //abstract methods
    public abstract String enterPrompts(String promptText, int expectedOutputTokens);
    public abstract String display();
    
    //tokens calculation method
    public int calculateTotalToken(String promptText, int expectedOutputTokens)
    {
        String[] prompt = promptText.trim().split(" "); //stores each word from the prompt to the array
        
        int inputTokens=0;
        
        for(String s : prompt)
        {
            inputTokens++; //increment for each word. Here, 1 word = 1 token
        }
        int totalTokens= inputTokens + expectedOutputTokens; //total tokens used
        if (totalTokens > contextWindow)
        {
            throw new IllegalArgumentException("Tokens exceeded the window size!");
        }
        return totalTokens;
    }
}