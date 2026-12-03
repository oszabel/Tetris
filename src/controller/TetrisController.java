package controller;

import model.Direction;
import model.GameConstants;
import model.TetrisLogic;
import model.score.ScoreBoard;
import model.tetromino.Tetromino;
import view.TetrisBoard;

import javax.swing.*;
import java.awt.event.*;

public class TetrisController {
    private final TetrisLogic tetrisLogic;
    private final TetrisBoard tetrisBoard;

    private Timer timer;
    private boolean fastDown = false;

    public TetrisController(TetrisLogic tetrisLogic, TetrisBoard tetrisBoard) {
        this.tetrisLogic = tetrisLogic;
        this.tetrisBoard = tetrisBoard;

        tetrisBoard.addKeyListener(tetrisKeyListener);
        tetrisBoard.addMouseListener(mouseListener);

        startNewGame();
    }

    private void startNewGame() {
        // TODO: 1. Stop previous game
        // TODO: 2. Start a new game
        // TODO: 3. Start a timer
        // TODO: 4. Request focus in window
        // TODO: 5. Repaint

        stop();
        tetrisLogic.newGame(GameConstants.NORMAL_ROW_COUNT, GameConstants.NORMAL_COL_COUNT);
        timer = new Timer(600, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
            }
        });
        timer.start();
        tetrisBoard.requestFocusInWindow();
        tetrisBoard.repaint();
    }

    private void pauseGame() {
        stop();
    }

    private void resumeGame() {
        ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
        scoreBoard.setPaused(false);
        timer.start();
    }

    private void stop() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }

    private void updateGame() {
        // TODO: 1. Get ScoreBoard
        // TODO: 2. If it's not gameOver, then get FallingTetromino and move
        // TODO: 3. Repaint

        ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
        if (!scoreBoard.isGameOver()) {
            Tetromino fallingTetromino = tetrisLogic.getFallingTetromino();
            if (tetrisLogic.canMove(fallingTetromino, Direction.DOWN)) {
                tetrisLogic.move(Direction.DOWN);
            } else {
                shapeHasLanded();
            }
        }
        tetrisBoard.repaint();
    }

    private void shapeHasLanded() {
        // TODO: 1. Get falling tetromino
        // TODO: 2. Add shape to tetrisLogic
        // TODO: 3. Get scoreBoard
        // TODO: 4. If falling tetromino's position < 2, then stop game and call setGameOver
        // TODO: 5. Else call addLines with removing lines
        // TODO: 6. Select tetromino

        Tetromino fallingTetromino = tetrisLogic.getFallingTetromino();
        tetrisLogic.addShape(fallingTetromino);
        ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
        if (fallingTetromino.getRowPosition() < 2) {
            stop();
            scoreBoard.setGameOver();
        } else {
           scoreBoard.addLines(tetrisLogic.removeLines());
        }
        tetrisLogic.selectTetromino();
    }

    private final KeyListener tetrisKeyListener = new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            // TODO: 1. Get ScoreBoard
            // TODO: 2. Is game is over, then return
            // TODO: 3. Get falling tetromino
            // TODO: 4. Use a switch on e.getKeyCode
            // TODO: 5. VK_UP: if falling t. can rotate, then rotate
            // TODO: 6. VK_LEFT: if falling can move to left, then move
            // TODO: 7. VK_RIGHT: if falling can move to right, then move
            // TODO: 8. VK_DOWN: if not fast down, then let it be, and move to the bottom of the panel
            // TODO: 9. Repaint board

            ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
            if (scoreBoard.isGameOver())
                return;
            Tetromino fallingTetromino = tetrisLogic.getFallingTetromino();
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP: case KeyEvent.VK_W:
                    if (tetrisLogic.canRotate(fallingTetromino))
                        tetrisLogic.rotate(fallingTetromino);
                    break;

                case KeyEvent.VK_LEFT: case KeyEvent.VK_A:
                    if (tetrisLogic.canMove(fallingTetromino, Direction.LEFT))
                        tetrisLogic.move(Direction.LEFT);
                    break;

                case KeyEvent.VK_RIGHT: case KeyEvent.VK_D:
                    if (tetrisLogic.canMove(fallingTetromino, Direction.RIGHT))
                        tetrisLogic.move(Direction.RIGHT);
                    break;

                case KeyEvent.VK_DOWN: case KeyEvent.VK_S:
                    if (!fastDown) {
                        fastDown = true;
                        while (tetrisLogic.canMove(fallingTetromino, Direction.DOWN)) {
                            tetrisLogic.move(Direction.DOWN);
                        }
                    }
                    break;

                case KeyEvent.VK_ESCAPE:
                    if (!scoreBoard.isPaused()) {
                        scoreBoard.setPaused(true);
                        pauseGame();
                    } else {
                        scoreBoard.setPaused(false);
                        resumeGame();
                    }

                    break;
            }
            tetrisBoard.repaint();
        }

        @Override
        public void keyReleased(KeyEvent e) {
            fastDown = false;
        }
    };

    private final MouseListener mouseListener = new MouseAdapter() {
        @Override
        public void mousePressed(MouseEvent e) {
            // TODO: 1. If game is over, then start a new game
            ScoreBoard scoreBoard = tetrisLogic.getScoreBoard();
            if (scoreBoard.isGameOver()) {
                startNewGame();
            }
            if (scoreBoard.isPaused()) {
                resumeGame();
            }
        }
    };
}
