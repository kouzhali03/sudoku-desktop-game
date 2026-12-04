package sudoku.view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class DifficultyTest {

    //when testing easy level the grid shouls have only 30 empty fields
    @Test
    public void testEasyLevel() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(30, countEmptyFields(board));
    }

    //when testing medium level the grid should have 50 empty fields
    @Test
   public void testMediumLevel() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        DifficultyEnum.MEDIUM.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(50, countEmptyFields(board));
    }

    //test that there are 70 empty fields when the hard level is chosen
    @Test
    public void testHardLevel() throws FillingBoardSudokuException {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        DifficultyEnum.HARD.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(70, countEmptyFields(board));
    }

    //helper method to count the number of fields empty
    private int countEmptyFields(SudokuBoard board) {
        int count = 0;

        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getField(row, col).getValue() == 0) {
                    count++;
                }
            }
        }

        return count;
    }

    
}