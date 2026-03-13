import java.io.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        /** Safe-lock Opening Algorithm Below **/

        System.out.println("##Initiate Operation Safe-lock##");
        // TODO: Your code goes here
        // You are expected to read the file given as the first command-line argument to read
        // safes arriving each minute. Then, use this data to instantiate a
        // OptimalScrollSolution object. You need to call optimalSafeOpeningAlgorithm() method
        // of your MaxScrollsDP object to get the solution, and finally print it using
        // printSolution() method of OptimalScrollSolution object.

        ArrayList<ArrayList<Integer>> safeInput = getSafeDataInput(args[0]);
        MaxScrollsDP dpMaxScrolls = new MaxScrollsDP(safeInput);
        OptimalScrollSolution scrollSolution = dpMaxScrolls.optimalSafeOpeningAlgorithm();
        scrollSolution.printSolution(scrollSolution);

        System.out.println("##Operation Safe-lock Completed##");



        /** Operation Artifact Algorithm Below **/

        System.out.println("##Initiate Operation Artifact##");
        // TODO: Your code goes here
        // You are expected to read the file given as the second command-line argument to read
        // each artifact. Then, use this data to instantiate an OptimalShipSolution object.
        // You need to call optimalArtifactCarryingAlgorithm() method
        // of your MinShipsGP object to get the solution, and finally print it using
        // printSolution() method of OptimalShipSolution object.

        ArrayList<Integer> artifactInput = getArtifactDataInput(args[1]);
        MinShipsGP gpMinShips = new MinShipsGP(artifactInput);
        OptimalShipSolution shipSolution = gpMinShips.optimalArtifactCarryingAlgorithm();
        shipSolution.printSolution(shipSolution);

        System.out.println("##Operation Artifact Completed##");



    }

    public static ArrayList<ArrayList<Integer>> getSafeDataInput(String fileName) {
        ArrayList<ArrayList<Integer>> safes = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine();
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split(",");
                int complexity = Integer.parseInt(parts[0].trim());
                int scroll = Integer.parseInt(parts[1].trim());

                ArrayList<Integer> safeInputPair = new ArrayList<>();
                safeInputPair.add(complexity);
                safeInputPair.add(scroll);

                safes.add(safeInputPair);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return safes;
    }

    public static ArrayList<Integer> getArtifactDataInput(String fileName) {
        ArrayList<Integer> artifacts = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            if (line != null) {
                String[] parts = line.trim().split(",");
                for (String s : parts) {
                    artifacts.add(Integer.parseInt(s.trim()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return artifacts;
    }
}