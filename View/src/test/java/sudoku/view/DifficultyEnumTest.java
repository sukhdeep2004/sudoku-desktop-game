package sudoku.view;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

/**
 * Unit test for {@link DifficultyEnum#clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(SudokuBoard)}.
 *
 * The test fills a real board with the real solver, clears cells for each difficulty, and checks:
 * 1. the number of cleared cells matches the difficulty (EASY 30, MEDIUM 50, HARD 70);
 * 2. every cell that was not cleared still holds its solution value.
 */
class DifficultyEnumTest {

    private static final int BOARD_SIZE = 9;

    @Test
    void clearsExpectedNumberOfCellsAndKeepsSolutionValues() throws Exception {
        DifficultyEnum[] difficulties = {DifficultyEnum.EASY, DifficultyEnum.MEDIUM, DifficultyEnum.HARD};
        int[] expectedCleared = {30, 50, 70};

        for (int i = 0; i < difficulties.length; i++) {
            SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
            board.solveGame();
            int[][] solution = readValues(board);

            difficulties[i].clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

            int[][] afterClear = readValues(board);
            int cleared = 0;
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (afterClear[row][col] == 0) {
                        cleared++;
                    } else {
                        assertEquals(solution[row][col], afterClear[row][col],
                                "remaining cell must keep its solution value at (" + row + "," + col + ")");
                    }
                }
            }
            assertEquals(expectedCleared[i], cleared, "wrong number of cleared cells for " + difficulties[i]);
        }
    }

    private static int[][] readValues(SudokuBoard board) {
        int[][] values = new int[BOARD_SIZE][BOARD_SIZE];
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                values[row][col] = board.getField(col, row).getValue();
            }
        }
        return values;
    }
}
