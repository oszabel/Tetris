package model;

import model.score.ScoreBoard;
import model.tetromino.Tetromino;
import model.tetromino.TetrominoShape;
import view.TetrisUIConstants;

import java.util.Arrays;

public class TetrisLogic {
    private int row, column;
    private int[][] grids;
    private Tetromino fallingTetromino, nextTetromino;
    private ScoreBoard scoreBoard;

    public TetrisLogic() { }

    public void newGame(int row, int column) {
        this.row = row;
        this.column = column;

        grids = new int[row][column];
        initGrid();

        if (scoreBoard == null) {
            scoreBoard = new ScoreBoard();
        }

        nextTetromino = new Tetromino(TetrominoShape.getRandomTetrominoType());

        selectTetromino();
        scoreBoard.reset();
    }

    public boolean canRotate(Tetromino tetromino) {
        // TODO: 1. Get Tetromino shape
        // TODO: 2. If the shape is O_SHAPE, then return false
        // TODO: 3. Initialize new array with 4x2 size
        // TODO: 4. Iterate through array elements from 0 to pos.length and get cloned coordinates
        // TODO: 5. Change pos values and negate row[0]
        // TODO: 6. Iterate through pos values, get col and row positions and set new ones
        // TODO: 7. After all, return true

        TetrominoShape tetrominoShape = tetromino.getShape();
        if (tetrominoShape == TetrominoShape.O_SHAPE)
            return false;

        int[][] tempGrid = new int[4][2];
        for (int i = 0; i < tempGrid.length; i++) {
            tempGrid[i] = tetromino.getClonedCoordinate(i);
        }

        for (int[] coord : tempGrid) {
            int x = coord[0];
            int y = coord[1];

            coord[0] = -1 * y;
            coord[1] = x;
        }

        for (int[] coord : tempGrid) {
            int r = tetromino.getRowPosition() + coord[1];
            int c = tetromino.getColumnPosition() + coord[0];

            if ((r < 0 || r >= row) || (c < 0 || c >= column))
                return false;

            if (grids[r][c] != GameConstants.EMPTY)
                return false;
        }

        return true;
    }

    public void rotate(Tetromino tetromino) {
        tetromino.rotate();
    }

    public void move(Direction direction) {
        // TODO: 1. If falling tetromino is not null, then modify row and col values
        if (fallingTetromino != null) {
            fallingTetromino.modifyRowPosition(direction.getY());
            fallingTetromino.modifyColumnPosition(direction.getX());
        }
    }

    public boolean canMove(Tetromino tetromino, Direction direction) {
        // TODO: 1. Foreach on tetromino coords, get new coordinates
        // TODO: 2. If the cell is not empty, then return false, else return true

        for (int[] coord : tetromino.getCoords()) {
            int row = tetromino.getRowPosition() + coord[1] + direction.getY();
            int col = tetromino.getColumnPosition() + coord[0] + direction.getX();

            if (grids[row][col] != GameConstants.EMPTY) {
                return false;
            }
        }

        return true;
    }

    public int removeLines() {
        // TODO: 1. Initialize a count variable to 0
        // TODO: 2. Nested for loop from 0 to row -1 and col -1
        // TODO: 3. If gameConstants empty then break, else remove line
        // TODO: 4. Return count

        int count = 0;
        for (int i = 0; i < row-1; i++) {
            boolean hasReachedEnd = true;

            for (int j = 0; j < column-1; j++) {
                if (grids[i][j] == GameConstants.EMPTY) {
                    hasReachedEnd = false;
                    break;
                }
            }

            if (hasReachedEnd) {
                removeLine(i);
                count++;
            }
        }

        return count;
    }

    private void removeLine(int line) {
        // TODO: 1. For from 0 to columns, set it empty
        // TODO: 2. For from 0 to columns, for from line to 0, float values
        for (int i = 0; i < column; i++) {
            grids[line][i] = GameConstants.EMPTY;
        }
        for (int i = 0; i < column; i++) {
            for (int j = line; j > 0; j--) {
                grids[j][i] = grids[j - 1][i];
            }
        }
    }

    public void addShape(Tetromino tetromino) {
        // TODO: 1. Get tetrominoShape
        // TODO: 2. Foreach on tetromino coordinates

        TetrominoShape tetrominoShape = tetromino.getShape();
        for (int[] coord : tetromino.getCoords()) {
            int row = tetromino.getRowPosition() + coord[1];
            int col = tetromino.getColumnPosition() + coord[0];

            grids[row][col] = tetrominoShape.ordinal();
        }
    }

    public void selectTetromino() {
        // TODO: 1. Set nextTetromino to fallingTetromino
        // TODO: 2. Set new Row and Column positions
        // TODO: 3. Set nextTetromino to new Tetromino instance

        fallingTetromino = nextTetromino;
        fallingTetromino.setRowPosition(1);
        fallingTetromino.setColumnPosition(5);
        nextTetromino = new Tetromino(TetrominoShape.getRandomTetrominoType());
    }

    private void initGrid() {
        // TODO: 1. For loop from 0 to row
        // TODO: 2. Fill array with empty
        // TODO: 3. For loop from 0 to column
        // TODO: 4. If it's border, then set it to BORDER type

        for (int i = 0; i < row; i++) {
            Arrays.fill(grids[i], GameConstants.EMPTY);
            for (int j = 0; j < column; j++) {
                if (i == row-1 || (j == 0 || j == column - 1)) {
                    grids[i][j] = GameConstants.BORDER;
                }
            }
        }
    }

    public Tetromino getFallingTetromino() {
        return fallingTetromino;
    }

    public Tetromino getNextTetromino() {
        return nextTetromino;
    }

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getGridValue(int row, int col) {
        return grids[row][col];
    }
}