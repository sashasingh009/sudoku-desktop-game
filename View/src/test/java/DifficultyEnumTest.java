import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;
import sudoku.view.DifficultyEnum;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DifficultyEnumTest {
    /**
     * Tests to see if the number of empty fields for EASY difficulty matches.
     */
    @Test
    void testClearsExpectedNumberOfFieldsForEASY() {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();

        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        int emptyFields = 0;
        for (int row = 0; row < 9; row++){
            for (int col = 0; col < 9; col++) {
                if (board.getField(col, row).getValue() == 0) {
                    emptyFields++;
                }
            }
        }

        assertEquals(30, emptyFields);
    }
}
