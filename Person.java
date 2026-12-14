import java.util.ArrayList;

public class Person {

    private String name;
    private ArrayList<Problem> problems = new ArrayList<>();

    public Person(String name) {
        this.name = name;
    }

    public void addProblem(Problem problem) {
        problems.add(problem);
    }

    public void solveProblem(String problemName) {

        for (Problem problem : problems) {

            if (problem.getName().equalsIgnoreCase(problemName)) {
                problem.solve();
                System.out.println(problemName + " has been solved.");
                return;
            }
        }

        System.out.println("Problem not found.");
    }

    public ArrayList<Problem> getUnsolvedProblems() {

        ArrayList<Problem> unsolvedProblems = new ArrayList<>();

        for (Problem problem : problems) {

            if (!problem.isSolved()) {
                unsolvedProblems.add(problem);
            }
        }

        return unsolvedProblems;
    }

    public String getName() {
        return name;
    }

}

