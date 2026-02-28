public class LeagueRanking {

    private Heap heap;

    public LeagueRanking(Team [] teams){
        heap = new Heap(teams.length);
        for (Team team : teams){
            heap.insert(team);
        }
    }

    public void displayRankings(){
        System.out.println("League Rankings :");
        int rank = 1;
        while (!heap.isEmpty()){
            Team team = heap.remove();
            System.out.println(rank + "." + team.getTeamName() +" " +" -Point : " + team.getTotalPoints() + "-" + "Goal Difference : " +team.getGoalDifference());
            rank++;
        }
    }

}

class Heap{
    private  Team [] heap;
    private int size;

    public Heap(int size){
        heap=new Team[size];
        this.size=0;
    }

    public int getParent(int index){
        return (index-1)/2;
    }
    public int getLeftChild(int index){
        return 2*(index)+1;
    }
    public int getRightChild(int index){
        return 2*index+2;
    }

    public void swap(int index1 , int index2){
        Team temp = heap[index1];
        heap[index1]=heap[index2];
        heap[index2]=temp;
    }

    public boolean isHigherPriority(Team team1 , Team team2){
        if (team1.getTotalPoints()>team2.getTotalPoints()){
            return true;
        }
        else if (team1.getTotalPoints()==team2.getTotalPoints()){
            return team1.getGoalDifference()>team2.getGoalDifference();
        }
        return false;
    }

    public void insert(Team team){
        if (size== heap.length){
            System.out.println("All teams have been added , no additions can be made");
        }
        heap[size]=team;
        int current=size;
        size++;

        while(current>0 && isHigherPriority(heap[current],heap[getParent(current)])){
            swap(current,getParent(current));
            current=getParent(current);
        }
    }



    public Team remove (){
        if (size==0){
            System.out.println("No team has been added yet");
        }
        Team root = heap[0];
        heap[0]=heap[--size];

        int current = 0;
        while (true) {
            int leftChild = getLeftChild(current);
            int rightChild = getRightChild(current);
            int largest = current;

            if (leftChild < size && isHigherPriority(heap[leftChild], heap[largest])) {
                largest = leftChild;
            }

            if (rightChild < size && isHigherPriority(heap[rightChild], heap[largest])) {
                largest = rightChild;
            }

            if (largest == current) {
                break;
            }

            swap(current, largest);
            current = largest;
        }
        return root;
    }

    public boolean isEmpty(){
        return size==0;
    }
    }

