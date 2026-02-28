public class Player {
    private String playerName;
    private int playerID;  //Unique
    private String position;
    public int goalsScored;

    Player next;


    public Player(String playerName, int playerID, String position) {
        this.playerName = playerName;
        this.playerID = playerID;
        this.position = position;
        this.goalsScored = 0; // initial goal for Player
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public int getPlayerID() {
        return this.playerID;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPosition() {
        return this.position;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public int getGoalsScored() {
        return this.goalsScored;
    }

    public void updateGoals(int goals) {
        this.goalsScored += goals;
    }

    public void goalScored() {
        this.goalsScored++;
        System.out.println(this.playerName + " scored" + " Total goals :" + this.goalsScored);
    }


}

class PlayerLinkedList {
    private Player firstPlayer;
    private Player lastPlayer;

    public PlayerLinkedList() {
        firstPlayer = null;
        lastPlayer = null;
    }

    public Player getFirstPlayer() {
        return firstPlayer;
    }

    public void setFirstPlayer(Player firstPlayer) {
        this.firstPlayer = firstPlayer;
    }


    public void addPlayer(Player player) {
        if (firstPlayer == null) {
            firstPlayer = player;
            lastPlayer = player;
        } else {
            lastPlayer.next = player;
            lastPlayer = player;
        }
    }


    public void deletePlayer(int playerID) {

        if (firstPlayer == null) {
            System.out.println("There is no players to be  deleted");
            return;
        } else if (firstPlayer.getPlayerID() == playerID) {
            firstPlayer = firstPlayer.next;
        } else {

            Player current = firstPlayer;
            Player current2 = firstPlayer;

            while (current != null && current.getPlayerID() != playerID) {
                current2 = current;
                current = current.next;
            }
            current2.next = current.next;

        }
    }

    public Player searchPlayer(int playerID) {
        Player current = firstPlayer;
        while (current != null) {
            if (current.getPlayerID() == playerID) {
                return current;
            }
            current = current.next;
        }
        return null;
    }


    // Random player method for showing any player scored in team
    public Player getRandomPlayer() {

        // If there is no player in team return null
        if (firstPlayer == null) {
            return null;
        }

        int playerCount = 0;
        Player temp = firstPlayer;

        // Counting all players
        while (temp != null) {
            playerCount++;
            temp = temp.next;
        }

        // Get Random Player
        int randomIndex = (int) (Math.random() * playerCount);
        temp = firstPlayer;
        for (int i = 0; i < randomIndex; i++) {
            temp = temp.next;
        }
        return temp;
    }


    public void printPlayers() {

        Player temp = firstPlayer;

        while (temp != null) {
            System.out.println("Player Name : " + temp.getPlayerName() + "  Player ID : " + temp.getPlayerID() + "  Player Position : " + temp.getPosition() + "  Player scored :" + temp.getGoalsScored());
            temp = temp.next;
        }


    }

}


class HashTablePlayer {
    private PlayerLinkedList[] playerTable;

    public HashTablePlayer(int size) {
        playerTable = new PlayerLinkedList[size];
        for (int i = 0; i < size; i++) {
            playerTable[i] = new PlayerLinkedList();
        }
    }

    public int hashPlayer(int key) {
        return key % playerTable.length;
    }

    public void insertPlayer(Player player) {
        int index = hashPlayer(player.getPlayerID());
        playerTable[index].addPlayer(player);
    }


    public Player searchPlayer(int playerID) {
        int index = hashPlayer(playerID);
        return playerTable[index].searchPlayer(playerID);
    }


    public void displayHashPlayer(int playerID) {
        Player playerForHash = this.searchPlayer(playerID);

        if (playerForHash != null) {
            System.out.println("Player : " + playerForHash.getPlayerName() + " is found ");
        } else {
            System.out.println("Player not found");
        }

    }
}

class BinarySearchTreePlayer {
    private Player root;
    private BinarySearchTreePlayer left;
    private BinarySearchTreePlayer right;

    public BinarySearchTreePlayer() {
        this.root = null;
        this.left = null;
        this.right = null;

    }


    public void insertPlayerBST(Player player) {

        if (root == null) {
            root = player;
            left = new BinarySearchTreePlayer();
            right = new BinarySearchTreePlayer();
        } else if (player.getPlayerID() > root.getPlayerID()) {
            right.insertPlayerBST(player);
        } else if (player.getPlayerID() < root.getPlayerID()) {
            left.insertPlayerBST(player);
        } else {
            return;
        }

    }

    public Player searchBST(int playerID) {
        if (root == null) {
            return null;
        }
        if (root.getPlayerID() == playerID) {
            return root;
        } else if (playerID < root.getPlayerID()) {
            return left.searchBST(playerID);
        } else {
            return right.searchBST(playerID);
        }
    }

    public void displaySearchBSTforPlayer(int playerID) {
        Player searchFor = this.searchBST(playerID);

        if (searchFor != null) {
            System.out.println("Player found :" + searchFor.getPlayerName());
        } else {
            System.out.println("The player not found");
        }
    }


}
