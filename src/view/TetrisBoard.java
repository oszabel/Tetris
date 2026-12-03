package view;

import model.GameConstants;
import model.TetrisLogic;
import model.score.ScoreBoard;
import model.tetromino.Tetromino;
import model.tetromino.TetrominoShape;

import javax.swing.*;
import java.awt.*;

public class TetrisBoard extends JPanel {
    private final TetrisLogic tetrisLogic;

    public TetrisBoard(TetrisLogic tetrisLogic) {
        this.tetrisLogic = tetrisLogic;

        setPreferredSize(new Dimension(
                TetrisUIConstants.GAME_WIDTH,
                TetrisUIConstants.GAME_HEIGHT
        ));

        setBackground(TetrisUIConstants.BACKGROUND_COLOR);
        setFocusable(true);
    }

    private void drawStartScreen(Graphics2D graphics2D) {
        graphics2D.setFont(TetrisUIConstants.MAIN_FONT);

        graphics2D.setColor(TetrisUIConstants.TITLE_BG_COLOR);
        graphics2D.fill(TetrisUIConstants.TITLE_RECTANGLE);
        graphics2D.fill(TetrisUIConstants.CLICK_RECTANGLE);

        graphics2D.setColor(TetrisUIConstants.TEXT_COLOR);
        graphics2D.drawString("Tetris", TetrisUIConstants.TITLE_POS_X, TetrisUIConstants.TITLE_POS_Y);

        graphics2D.setFont(TetrisUIConstants.SMALL_FONT);
        graphics2D.drawString("Click to start", TetrisUIConstants.CLICK_POS_X, TetrisUIConstants.CLICK_POS_Y);
    }

    private void drawPauseScreen(Graphics2D graphics2D) {
        graphics2D.setFont(TetrisUIConstants.MAIN_FONT);

        graphics2D.setColor(TetrisUIConstants.TITLE_BG_COLOR);
        graphics2D.fill(TetrisUIConstants.TITLE_RECTANGLE);
        graphics2D.fill(TetrisUIConstants.CLICK_RECTANGLE);

        graphics2D.setColor(TetrisUIConstants.TEXT_COLOR);
        graphics2D.drawString("Pause", TetrisUIConstants.TITLE_POS_X, TetrisUIConstants.TITLE_POS_Y);

        graphics2D.setFont(TetrisUIConstants.SMALL_FONT);
        graphics2D.drawString("Click to resume", TetrisUIConstants.CLICK_POS_X, TetrisUIConstants.CLICK_POS_Y);
    }

    private void drawSquare(Graphics2D g, int colorIndex, int r, int c) {
        g.setColor(TetrisUIConstants.COLORS[colorIndex]);
        int x = TetrisUIConstants.LEFT_MARGIN + c * TetrisUIConstants.BLOCK_SIZE;
        int y = TetrisUIConstants.TOP_MARGIN + r * TetrisUIConstants.BLOCK_SIZE;
        g.fillRect(x, y, TetrisUIConstants.BLOCK_SIZE, TetrisUIConstants.BLOCK_SIZE);

        g.setStroke(TetrisUIConstants.SMALL_STROKE);
        g.setColor(TetrisUIConstants.SQUARE_BORDER);
        g.drawRect(x, y, TetrisUIConstants.BLOCK_SIZE, TetrisUIConstants.BLOCK_SIZE);
    }

    private void drawUI(Graphics2D graphics2D) {
        graphics2D.setColor(TetrisUIConstants.GRID_COLOR);
        graphics2D.fill(TetrisUIConstants.GRID_RECTANGLE);

        int row = tetrisLogic.getRow();
        int column = tetrisLogic.getColumn();
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < column; c++) {
                int value = tetrisLogic.getGridValue(r, c);
                if (value > GameConstants.EMPTY) {
                    drawSquare(graphics2D, value, r, c);
                }
            }
        }

        graphics2D.setStroke(TetrisUIConstants.LARGE_STROKE);
        graphics2D.setColor(TetrisUIConstants.GRID_BORDER_COLOR);
        graphics2D.draw(TetrisUIConstants.GRID_RECTANGLE);
        graphics2D.draw(TetrisUIConstants.PREVIEW_RECTANGLE);

        drawScoreBoard(graphics2D);
        drawPreview(graphics2D);
    }

    private void drawScoreBoard(Graphics2D graphics2D) {
        ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
        int x = TetrisUIConstants.SCORE_POS_X;
        int y = TetrisUIConstants.SCORE_POS_Y;
        graphics2D.setColor(TetrisUIConstants.TEXT_COLOR);
        graphics2D.setFont(TetrisUIConstants.SMALL_FONT);
        graphics2D.drawString(String.format("High score %6d", scoreBoard.getTopScore()), x, y);
        graphics2D.drawString(String.format("Lines      %6d", scoreBoard.getLines()), x, y + 30);
        graphics2D.drawString(String.format("Score      %6d", scoreBoard.getScore()), x, y + 60);
    }

    private void drawPreview(Graphics2D graphics2D) {
        int minX = 5, minY = 5, maxX = 0, maxY = 0;
        Tetromino nextTetromino = tetrisLogic.getNextTetromino();
        for (int[] p : nextTetromino.getCoords()) {
            minX = Math.min(minX, p[0]);
            minY = Math.min(minY, p[1]);
            maxX = Math.max(maxX, p[0]);
            maxY = Math.max(maxY, p[1]);
        }
        double cx = TetrisUIConstants.PREVIEW_CENTER_X - ((minX + maxX + 1) / 2.0 * TetrisUIConstants.BLOCK_SIZE);
        double cy = TetrisUIConstants.PREVIEW_CENTER_Y - ((minY + maxY + 1) / 2.0 * TetrisUIConstants.BLOCK_SIZE);

        graphics2D.translate(cx, cy);

        TetrominoShape tetrominoShape = nextTetromino.getShape();
        for (int[] p : tetrominoShape.getCoordinatesCopy())
            drawSquare(graphics2D, tetrominoShape.ordinal(), p[1], p[0]);
        graphics2D.translate(-cx, -cy);
    }

    private void drawFallingShape(Graphics2D g) {
        // TODO: 1. Get falling tetromino
        // TODO: 2. Get index for fallingTetromino
        // TODO: 3. Foreach on fallingTetromino coordinates
        // TODO: 4. Draw square

        Tetromino fallingTetromino = tetrisLogic.getFallingTetromino();
        TetrominoShape tetrominoShape = fallingTetromino.getShape();
        int index = tetrominoShape.ordinal();

        for (int[] coord : fallingTetromino.getCoords()) {
            int row = fallingTetromino.getRowPosition() + coord[1];
            int col =  fallingTetromino.getColumnPosition() + coord[0];
            drawSquare(g, index, row, col);
        }
    }

    @Override
    public void paintComponent(Graphics graphics) {
        // TODO: 1. Call super.paintComponent
        // TODO: 2. Get graphics object
        // TODO: 3. Set RenderingHint 2x
        // TODO: 4. Call drawUI
        // TODO: 5. Get ScoreBoard from tetrisLogic
        // TODO: 6. Check if game is over
        // TODO: 7. Call getDefaultToolKit and sync

        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        drawUI(graphics2D);
        ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();

        if (scoreBoard.isGameOver()) {
            drawStartScreen(graphics2D);
        } else if (scoreBoard.isPaused()) {
            drawPauseScreen(graphics2D);
        } else {
            drawFallingShape(graphics2D);
        }

        Toolkit.getDefaultToolkit().sync();
    }
}
