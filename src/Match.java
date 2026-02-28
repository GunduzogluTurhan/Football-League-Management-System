public class Match {
    Team team1;
    Team team2;
    int scoreTeam1;
    int scoreTeam2;
    Match next; // referance for Queue and Stack

    public Match(Team team1, Team team2) {
        this.team1 = team1;
        this.team2 = team2;
    }



    public void matchSimulation() {
        this.scoreTeam1 = (int) (Math.random() * 7);
        this.scoreTeam2 = (int) (Math.random() * 7);

        for (int i=0;i<scoreTeam1;i++){
            team1.scoreGoal();
        }

        for (int i=0;i<scoreTeam2;i++){
            team2.scoreGoal();
        }


        if (scoreTeam1 > scoreTeam2) {
            team1.updateTeamPoints(3, scoreTeam1 - scoreTeam2);
            team2.updateTeamPoints(0, scoreTeam2 - scoreTeam1);
        } else if (scoreTeam2 > scoreTeam1) {
            team2.updateTeamPoints(3, scoreTeam2 - scoreTeam1);
            team1.updateTeamPoints(0, scoreTeam1 - scoreTeam2);
        } else {
            team1.updateTeamPoints(1, 0); // In draw situation goal scored and goal conceded is equal
            team2.updateTeamPoints(1, 0); // In draw situation goal scored and goal conceded is equal
        }
    }
}

     class QueueMatch{
        private Match front;
        private Match rear;
        private int size;
        private int count;

        public QueueMatch(int size){
            this.front=null;
            this.rear=null;
            this.size=size;
            this.count=0;
        }

        public void enqueue(Match match){

            if (isFull()){
                System.out.println("The fixture is ready. No more additions can be made");
            }
            else {

                if (isEmpty()) {
                    front = match;
                    rear = match;
                    System.out.println("First match added to fixture");
                } else {
                    rear.next = match;
                    rear = match;
                    System.out.println();
                }
            }
            count++;
        }


        public Match dequeue(){
            if (isEmpty()){
                System.out.println("League fixtrue not yet available");
                return null;
            }

                Match temp = front;
                front = front.next;
                if (front == null) {
                    rear = null;
                    System.out.println("All matches played");

                }
                count--;
                 return temp;

        }

        public Match peek(){
            return front;
        }

        public boolean isFull(){
            return count==size;
        }

        public boolean isEmpty(){
            return this.count==0;
        }


        public void scheduleAllMatches(Team [] teams){


            for (int i=0;i<teams.length;i++){
                for (int j=i+1;j< teams.length;j++){
                    Match matches = new Match(teams[i],teams[j]);
                    enqueue(matches);

                }
            }

        }

    }



     class StackMatch{
        private Match top;
        private int size;
        private int count;

        public StackMatch(int size){
            this.size=size;
            this.top=null;
            this.count=0;

        }

        public void push(Match match){

            if (isFull()){
                System.out.println("Match schedule is complete. No more matches can be added.");
            }
            else {

                if (isEmpty()) {
                    top = match;
                    System.out.println("First match result added succesfully");
                    count++;
                }
                else {
                    match.next = top;
                    top = match;
                    System.out.println("New match result has been added");
                }
            }
            count++;
        }

        public Match pop(){
            if (isEmpty()){
                System.out.println("There is no match result to remove.");
                return null;
            }
            Match temp = top;
                top=top.next;
                System.out.println("The last match played has removed from the list.");

                count--;
            return temp;
        }

        public boolean isEmpty(){
            return count==0;
        }


        public boolean isFull(){
            return count==size;
        }


            }





