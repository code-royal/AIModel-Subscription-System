import java.util.ArrayList;

/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProPlan extends AIModel
{
    //attributes
    private int teamSlots;
    
    //arraylist creation
    private ArrayList<String> team = new ArrayList<>();
    
    //constructor
    public ProPlan(String modelName, double price, int tokens, int contextWindow, int teamSlots){
        super(modelName, price, tokens, contextWindow);
        this.teamSlots = teamSlots;
    }

    //getter method
    public int getTeamSlots(){
        return this.teamSlots;
    }

    public ArrayList<String> getTeam(){
        return team;
    }
    
    //enter prompts method
    public String enterPrompts(String promptText, int expectedOutputTokens){
        int totalTokens = calculateTotalToken(promptText, expectedOutputTokens);
        return "Prompt Submitted. Tokens used: " + totalTokens;
    }
    
    //adding team members
    public String addTeamMembers(String memberName){
        if (memberName == null || memberName.isEmpty()){
            return "You must enter a name."; //if member name input is empty
        }
        if (getTeamSlots() > 0){
            team.add(memberName); //adds member to the arraylist
            this.teamSlots--; //adding 1 member means 1 slot reduced
            return memberName + " added to the team successfully.\nRemaining team slots:\t" + getTeamSlots();
        }
        else {
            return "Team slots full.";
        }
    }

    //removing team members
    public String removeTeamMembers(String memberName){
        if (memberName == null || memberName.isEmpty()){
            return "You must enter a name."; //if member name input is empty
        }
        for (int i = 0; i < team.size(); i++){
            if (team.get(i).equalsIgnoreCase(memberName)){
                team.remove(i); //remove member from the arraylist if name matches
                this.teamSlots++; //removing 1 member means 1 slot increased
                return memberName + " removed successfully.\tRemaining team slots:" + getTeamSlots();
            }
        }
        return "Team member of provided name doesn't exist.";
    }
    
    //plan type method
    public String getPlanType(){
        return "Pro Plan";
    }
    
    @Override
    public String display(){
        return String.format("Model Name: %s\tPrice: %.2f Nrs\tParameters: %dB\tContext Window Size: %dK\tTeam Slots: %d", super.getModelName(), super.getPrice(), super.getParams(), super.getContextWindow(), getTeamSlots());
    }
}
