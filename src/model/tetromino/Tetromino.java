package model.tetromino;

public class Tetromino {
    private final TetrominoShape shape;
    private int rowPosition, columnPosition;
    private int[][] coords;

    public Tetromino(TetrominoShape shape) {
        this.shape = shape;

        reset();
    }

    public void reset() {
        coords = shape.getCoordinatesCopy();
    }

    public void rotate() {
        // TODO: 1. If shape is not O_SHAPE
        // TODO: 2. Foreach int[] rows on coords
        // TODO: 3. change values and negate row[0]

        if (shape != TetrominoShape.O_SHAPE) {
            for (int[] rows : coords) {
                int x = rows[0];
                int y = rows[1];

                rows[0] = -1 * y;
                rows[1] = x;
            }
        }
    }

    public int[] getClonedCoordinate(int i) {
        return coords[i].clone();
    }

    public TetrominoShape getShape() {
        return shape;
    }

    public int getRowPosition() {
        return rowPosition;
    }

    public int getColumnPosition() {
        return columnPosition;
    }

    public int[][] getCoords() {
        return coords;
    }

    public void setRowPosition(int rowPosition) {
        this.rowPosition = rowPosition;
    }

    public void setColumnPosition(int columnPosition) {
        this.columnPosition = columnPosition;
    }

    public void modifyRowPosition(int dx) {
        rowPosition += dx;
    }

    public void modifyColumnPosition(int dy) {
        columnPosition += dy;
    }
}
