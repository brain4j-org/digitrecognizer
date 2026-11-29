package it.echo.digitrecognizer.ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;

import org.junit.jupiter.api.Test;

class DigitCanvasTest {

    @Test
    void rightClickClearsTheCanvas() {
        DigitCanvas canvas = newCanvas();
        boolean[] lastChange = new boolean[1];
        canvas.setListener(hasInk -> lastChange[0] = hasInk);

        drawDot(canvas, 200, 200);
        assertTrue(canvas.hasInk());
        assertTrue(lastChange[0]);

        canvas.dispatchEvent(mouseEvent(canvas, MouseEvent.MOUSE_PRESSED,
            InputEvent.BUTTON3_DOWN_MASK, 200, 200, MouseEvent.BUTTON3));
        canvas.dispatchEvent(mouseEvent(canvas, MouseEvent.MOUSE_RELEASED,
            0, 200, 200, MouseEvent.BUTTON3));

        assertFalse(canvas.hasInk());
        assertFalse(canvas.canUndo());
        assertFalse(lastChange[0]);
    }

    @Test
    void leftClickStillDraws() {
        DigitCanvas canvas = newCanvas();

        drawDot(canvas, 200, 200);

        assertTrue(canvas.hasInk());
        assertTrue(canvas.canUndo());
    }

    @Test
    void eraserRemovesInkAndUndoRestoresIt() {
        DigitCanvas canvas = newCanvas();
        canvas.setBrushCells(3f);

        drawDot(canvas, 200, 200);
        assertTrue(canvas.hasInk());

        canvas.setEraser(true);
        drawDot(canvas, 200, 200);

        assertFalse(canvas.hasInk());

        canvas.undo();

        assertTrue(canvas.hasInk());
    }

    private static DigitCanvas newCanvas() {
        DigitCanvas canvas = new DigitCanvas();
        canvas.setSize(400, 400);
        return canvas;
    }

    private static void drawDot(DigitCanvas canvas, int x, int y) {
        canvas.dispatchEvent(mouseEvent(canvas, MouseEvent.MOUSE_PRESSED,
            InputEvent.BUTTON1_DOWN_MASK, x, y, MouseEvent.BUTTON1));
        canvas.dispatchEvent(mouseEvent(canvas, MouseEvent.MOUSE_RELEASED,
            0, x, y, MouseEvent.BUTTON1));
    }

    private static MouseEvent mouseEvent(DigitCanvas canvas, int id, int modifiers,
                                         int x, int y, int button) {
        return new MouseEvent(canvas, id, System.currentTimeMillis(), modifiers,
            x, y, 1, false, button);
    }
}
