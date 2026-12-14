import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    @Test
    public void testThatPersonCanAddProblem() {

        Person person = new Person("Ehis");

        Problem problem = new Problem("School fees", ProblemType.EDUCATION);

        person.addProblem(problem);

        assertEquals(1, person.getUnsolvedProblems().size());
    }

    @Test
    public void testThatPersonCanSolveProblem() {

        Person person = new Person("Ehis");

        Problem problem = new Problem("School fees", ProblemType.EDUCATION);

        person.addProblem(problem);

        person.solveProblem("School fees");

        assertTrue(problem.isSolved());
    }

    @Test
    public void testThatPersonCanGetAllUnsolvedProblems() {

        Person person = new Person("Ehis");

        Problem firstProblem = new Problem("School fees", ProblemType.EDUCATION);

        Problem secondProblem = new Problem("Business debt", ProblemType.BUSINESS);

        person.addProblem(firstProblem);
        person.addProblem(secondProblem);

        ArrayList<Problem> unsolvedProblems = person.getUnsolvedProblems();

        assertEquals(2, unsolvedProblems.size());
    }

    @Test
    public void testThatSolvedProblemsAreNotIncludedInUnsolvedProblems() {

        Person person = new Person("Ehis");

        Problem firstProblem = new Problem("School fees", ProblemType.EDUCATION);

        Problem secondProblem = new Problem("Business debt", ProblemType.BUSINESS);

        person.addProblem(firstProblem);
        person.addProblem(secondProblem);

        person.solveProblem("School fees");

        ArrayList<Problem> unsolvedProblems = person.getUnsolvedProblems();

        assertEquals(1, unsolvedProblems.size());

    }

}

