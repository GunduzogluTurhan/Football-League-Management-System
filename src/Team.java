public class Team {
    private String teamName;
    private int teamID;
    PlayerLinkedList playerList;
    int totalPoints;
    int goalDifference;





    public Team(String teamName , int teamID , int totalPoints , int goalDifference){
        this.teamName=teamName;
        this.teamID=teamID;
        this.totalPoints=0;
        this.goalDifference=0;
        this.playerList = new PlayerLinkedList();

    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public PlayerLinkedList getPlayerList() {
        return playerList;
    }

    public void setPlayerList(PlayerLinkedList playerList) {
        this.playerList = playerList;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }

    public int getGoalDifference() {
        return goalDifference;
    }

    public void setGoalDifference(int goalDifference) {
        this.goalDifference = goalDifference;
    }

    public void addPlayerToTeam(Player player){
      playerList.addPlayer(player);
    }

    public void deletePlayerFromTeam(int playerID){
        playerList.deletePlayer(playerID);
    }
    public boolean updatePlayerInTeam(String newPlayerName , int playerID , String newPosition , int newGoalsScored){
        Player player = playerList.searchPlayer(playerID);

        if (player!=null){
            player.setPlayerName(newPlayerName);
            player.setPosition(newPosition);
            player.setGoalsScored(newGoalsScored);
            return true;
        }
        return false;
    }

    public void updateTeamPoints(int points , int goalDifference){
        this.totalPoints+=points;
        this.goalDifference=goalDifference;
    }

    public void scoreGoal(){
        PlayerLinkedList players = this.getPlayerList();
        Player randomPlayer = players.getRandomPlayer();

        if (randomPlayer!=null){
            randomPlayer.goalScored();
        }

    }

    public boolean updateTeamInformation(String newName , int newTeamID , int newTotalPoints ,int newGoalDifference){


        if (this.teamID==newTeamID){
            this.teamName=newName;
            this.totalPoints=newTotalPoints;
            this.goalDifference=newGoalDifference;
            return true;
        }
        return false;
    }


    public void displayTeamInfo(){
        System.out.println("Team Name :" + teamName);
        System.out.println("Team ID : " + teamID);
        System.out.println("Team point :" + totalPoints);
        System.out.println("Goal Difference :" + goalDifference);
        System.out.println("Players of team : ");
        playerList.printPlayers();
    }



}


class TeamHashTable{
    private Team [] teamTable;

    public TeamHashTable(int size){
        this.teamTable = new Team[size];
    }

    public int hashTeam(int key){
        return key % teamTable.length;
    }

    public void insert(Team team){
        int index = hashTeam(team.getTeamID());

        while (teamTable[index]!=null){
            index = (index+1) % teamTable.length;
        }
        teamTable[index]=team;
    }

    public Team SearchHash (int teamID){
        int index = hashTeam(teamID);

        while(teamTable[index]!=null){
            if (teamTable[index].getTeamID()==teamID){
                return teamTable[index];
            }
            index = (index+1) % teamTable.length;
        }
        return null;
    }

    public void displayHashTeam(int teamID){
        Team hashForTeam = this.SearchHash(teamID);

        if (hashForTeam!=null){
            System.out.println("Team found : " +hashForTeam.getTeamName());
        }
        else {
            System.out.println("Team not found...");
        }
    }


}

class BinarySearchTreeTeam{
    private Team root;
    private BinarySearchTreeTeam left;
    private BinarySearchTreeTeam right;

    public BinarySearchTreeTeam(){
        this.root=null;
        this.left=null;
        this.right=null;
    }

    public void insertTeamBST(Team team){
        if (root==null){
            root=team;
            left=new BinarySearchTreeTeam();
            right=new BinarySearchTreeTeam();
        }
        else if (team.getTeamID()> root.getTeamID()){
            right.insertTeamBST(team);
        }
        else if (team.getTeamID()<root.getTeamID()){
            left.insertTeamBST(team);
        }
        else {
            return;
        }

    }

    public Team searchTeamBST(int teamID){
        if (root==null){
            return null;
        }

        else if (root.getTeamID()==teamID){
            return root;
        }
        else if (teamID>root.getTeamID()){
            return right.searchTeamBST(teamID);
        }
        else {
            return left.searchTeamBST(teamID);
        }
    }

    public void displaySearchBSTforTeam(int teamID){
        Team searchforTeam = this.searchTeamBST(teamID);

        if (searchforTeam!=null){
            System.out.println("Team found : " +searchforTeam.getTeamName());
        }
        else {
            System.out.println("Team not found.");
        }
    }


}
