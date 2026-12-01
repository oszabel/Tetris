import controller.TetrisController;
import model.TetrisLogic;
import view.TetrisBoard;
import view.TetrisFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TetrisLogic model = new TetrisLogic();

            TetrisBoard board = new TetrisBoard(model);
            TetrisFrame frame = new TetrisFrame(board);

            TetrisController controller = new TetrisController(model, board);

            frame.setVisible(true);

            SwingUtilities.invokeLater(board::requestFocusInWindow);
        });
    }
}