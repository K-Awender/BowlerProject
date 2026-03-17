
/**
 * @author (Korbin Awender)
 * @version (2/27/2026)
 */
public class Bowler {
    private int bowlerNumber;
    private int score1;
    private int score2;
    private int score3;
    
    // Constructor
    public Bowler(int bowlerNumber, int score1, int score2, int score3) {
        this.bowlerNumber = bowlerNumber;
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
    }
    
    // Getters
    public int getBowlerNumber() { return bowlerNumber; }
    public int getScore1() { return score1; }
    public int getScore2() { return score2; }
    public int getScore3() { return score3; }
    
    // Setters
    public void setBowlerNumber(int bowlerNumber) { this.bowlerNumber = bowlerNumber; }
    public void setScore1(int score1) { this.score1 = score1; }
    public void setScore2(int score2) { this.score2 = score2; }
    public void setScore3(int score3) { this.score3 = score3; }
    
    // Average score method
    public double getAverage() {
        return (score1 + score2 + score3) / 3.0;
    }
    
    // Total score method
    public int getSeriesTotal() {
        return score1 + score2 + score3;
    }
}