package view;

import com.sun.tools.javac.Main;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;

public class TetrisFrame extends JFrame {
    public TetrisFrame(TetrisBoard board) {
        // TODO: 1. Set title to "Tetris"
        // TODO: 2. Set resizable to false
        // TODO: 3. Set default close operation to EXIT_ON_CLOSE
        // TODO: 4. Add board to BorderLayout CENTER on contentpane
        // TODO: 5. Pack frame
        // TODO: 6. Set location relative to null

        this.setTitle("Tetris");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        List<Image> icons = loadIcons(
                "/view/resources/icons/tetris-16.png",
                "/view/resources/icons/tetris-32.png",
                "/view/resources/icons/tetris-48.png",
                "/view/resources/icons/tetris-64.png",
                "/view/resources/icons/tetris-128.png",
                "/view/resources/icons/tetris-256.png"
        );

        if (!icons.isEmpty()) {
            this.setIconImages(icons);

            if (Taskbar.isTaskbarSupported() && Taskbar.getTaskbar().isSupported(Taskbar.Feature.ICON_IMAGE)) {
                Taskbar.getTaskbar().setIconImage(icons.get(icons.size() - 1));
            }
        }

        this.add(board, BorderLayout.CENTER);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private List<Image> loadIcons(String... paths) {
        List<Image> icons = new ArrayList<>();
        for (String path : paths) {
            URL url = getClass().getResource(path);
            if (url != null) {
                try {
                    icons.add(ImageIO.read(url));
                } catch (IOException e) {
                    System.err.println("Failed to load image " + path);
                }
            }
        }
        return icons;
    }
}
