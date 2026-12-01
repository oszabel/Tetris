package model.tetromino;

import java.util.Map;
import java.util.Random;

public enum TetrominoShape {
    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][X][ ][ ][ ]
     *  [ ][X][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][ ][ ][ ]
    */
    S_SHAPE(new int[][]{{0, -1}, {0, 0}, {-1, 0}, {-1, 1}}),

    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][ ][X][ ]
     *  [ ][ ][X][X][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][ ][ ][ ]
     */
    Z_SHAPE(new int[][]{{0, -1}, {0, 0}, {1, 0}, {1, 1}}),

    /*
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][ ][ ][ ]
     */
    I_SHAPE(new int[][]{{0, -1}, {0, 0}, {0, 1}, {0, 2}}),

    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][X][X][X][ ]
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][ ][ ][ ]
     */
    T_SHAPE(new int[][]{{-1, 0}, {0, 0}, {1, 0}, {0, 1}}),

    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][X][X][ ]
     *  [ ][ ][X][X][ ]
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][ ][ ][ ]
     */
    O_SHAPE(new int[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}}),

    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][X][X][ ][ ]
     *  [ ][ ][ ][ ][ ]
     */
    J_SHAPE(new int[][]{{-1, -1}, {0, -1}, {0, 0}, {0, 1}}),

    /*
     *  [ ][ ][ ][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][ ][ ]
     *  [ ][ ][X][X][ ]
     *  [ ][ ][ ][ ][ ]
     */
    L_SHAPE(new int[][]{{1, -1}, {0, -1}, {0, 0}, {0, 1}});

    private final int[][] coordinates;

    TetrominoShape(int[][] coordinates) {
        this.coordinates = coordinates;
    }

    public int[][] getCoordinatesCopy() {
        // TODO: 1. Initialize a new array with 4x2 size
        // TODO: 2. For iteration from 0 to result.length
        // TODO: 3. Copy array
        // TODO: 4. Return result

        int[][] result = new int[4][2];

        for (int i = 0; i < result.length; i++) {
            result[i] = coordinates[i].clone();
        }

        return result;
    }

    public static TetrominoShape getRandomTetrominoType() {
        // TODO: 1. Get enum values
        // TODO: 2. Initialize new Random object
        // TODO: 3. Get index between 0 and values.length
        // TODO: 4. Return appropriate value

        TetrominoShape[] shapes =  TetrominoShape.values();
        Random random = new Random();
        int index = random.nextInt(0, shapes.length);

        return shapes[index];
    }
}
