import java.util.ArrayList;

public class OptimalScrollSolution {
    private final ArrayList<ArrayList<Integer>> safeSet;
    private final int solution;

    OptimalScrollSolution(ArrayList<ArrayList<Integer>> safeSet, int solution) {
        this.safeSet = safeSet;
        this.solution = solution;
    }

    public int getSolution() {
        return solution;
    }

    public ArrayList<ArrayList<Integer>> getSafeSet() {
        return safeSet;
    }

    public void printSolution(OptimalScrollSolution solution) {
        // Print your OptimalScrollSolution object in the format provided in the assignment pdf.
        System.out.println("Maximum scrolls acquired: " + solution.getSolution());
        System.out.print("For the safe set of :[");

        ArrayList<ArrayList<Integer>> safeSetList = solution.getSafeSet();
        for (int i=0;i < safeSetList.size();i++) {
            ArrayList<Integer> safeSetPair = safeSetList.get(i);
            System.out.print("[" + safeSetPair.get(0) + ", " + safeSetPair.get(1) + "]");

            if(i != safeSetList.size() - 1){
                System.out.print(", ");
            }

        }

        System.out.println("]");
    }
}
