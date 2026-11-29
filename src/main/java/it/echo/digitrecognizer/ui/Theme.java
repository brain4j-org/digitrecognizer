package it.echo.digitrecognizer.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.util.Arrays;

import javax.swing.UIManager;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

/**
 * Holds the active color palette and configures FlatLaf for the dark and light
 * interface modes.
 */
public final class Theme {

    /**
     * Supported interface palettes.
     */
    public enum Mode {
        DARK,
        LIGHT
    }

    private record Palette(
        Color night,
        Color surface,
        Color surfaceRaised,
        Color canvas,
        Color bone,
        Color boneSoft,
        Color muted,
        Color faint,
        Color line,
        Color lineSoft,
        Color accent,
        Color accentSoft,
        Color green,
        Color warning,
        Color danger) {
    }

    private static final Palette DARK_PALETTE = new Palette(
        new Color(0x131311),
        new Color(0x1B1A17),
        new Color(0x25231E),
        new Color(0x0F0F0D),
        new Color(0xF1ECE1),
        new Color(0xD6D0C3),
        new Color(0xB8B1A4),
        new Color(0x8F887A),
        new Color(0x35322B),
        new Color(0x292721),
        new Color(0xE25833),
        new Color(0x5B2A1D),
        new Color(0x7FAE8D),
        new Color(0xD0A35A),
        new Color(0xE07A6A));

    private static final Palette LIGHT_PALETTE = new Palette(
        new Color(0xF4F1E9),
        new Color(0xFFFFFF),
        new Color(0xF7F3EA),
        new Color(0xFAF7F0),
        new Color(0x1C1B18),
        new Color(0x3D3A33),
        new Color(0x6E6759),
        new Color(0x9A9283),
        new Color(0xD7D0C2),
        new Color(0xE8E2D6),
        new Color(0xD94B26),
        new Color(0xF4D5CA),
        new Color(0x4C7A58),
        new Color(0xA9742A),
        new Color(0xB8402C));

    // Active colors: they are reassigned when the theme changes and every
    // component reads them again while painting.
    public static Color NIGHT;
    public static Color SURFACE;
    public static Color SURFACE_RAISED;
    public static Color CANVAS;
    public static Color BONE;
    public static Color BONE_SOFT;
    public static Color MUTED;
    public static Color FAINT;
    public static Color LINE;
    public static Color LINE_SOFT;
    public static Color ACCENT;
    public static Color ACCENT_SOFT;
    public static Color GREEN;
    public static Color WARNING;
    public static Color DANGER;

    // Compatibility aliases used by the existing components.
    public static Color BG;
    public static Color PAPER;
    public static Color PAPER_LIGHT;
    public static Color PAPER_DEEP;
    public static Color INK;
    public static Color INK_SOFT;
    public static Color CARD_TOP;
    public static Color CARD_BOTTOM;
    public static Color CARD_INNER;
    public static Color BORDER;
    public static Color BORDER_SOFT;
    public static Color TEXT;
    public static Color MINT;
    public static Color SUCCESS;

    private static final String BODY_FAMILY = pickFamily(
        "Cantarell", "Noto Sans", "Adwaita Sans", "Segoe UI", "SansSerif");
    private static final String MONO_FAMILY = pickFamily(
        "JetBrains Mono", "Fira Code", "DejaVu Sans Mono", "Monospaced");

    public static final Font FONT = new Font(BODY_FAMILY, Font.PLAIN, 15);
    public static final Font MONO = new Font(MONO_FAMILY, Font.PLAIN, 13);
    private static final float TYPE_STEP = 1f;

    private static Mode mode = Mode.DARK;

    static {
        applyPalette(DARK_PALETTE);
    }

    private Theme() {
    }

    /**
     * Installs the default dark theme.
     */
    public static void install() {
        setMode(Mode.DARK);
    }

    /**
     * Returns the active palette mode.
     *
     * @return the active mode
     */
    public static Mode mode() {
        return mode;
    }

    /**
     * Switches the look and feel and the palette used by the custom components.
     * Call it from the Swing event dispatch thread.
     *
     * @param newMode the palette to activate
     */
    public static void setMode(Mode newMode) {
        mode = newMode;

        if (mode == Mode.LIGHT) {
            FlatLightLaf.setup();
        } else {
            FlatDarkLaf.setup();
        }

        applyPalette(mode == Mode.LIGHT ? LIGHT_PALETTE : DARK_PALETTE);
        applyUiDefaults();
    }

    private static void applyPalette(Palette palette) {
        NIGHT = palette.night();
        SURFACE = palette.surface();
        SURFACE_RAISED = palette.surfaceRaised();
        CANVAS = palette.canvas();
        BONE = palette.bone();
        BONE_SOFT = palette.boneSoft();
        MUTED = palette.muted();
        FAINT = palette.faint();
        LINE = palette.line();
        LINE_SOFT = palette.lineSoft();
        ACCENT = palette.accent();
        ACCENT_SOFT = palette.accentSoft();
        GREEN = palette.green();
        WARNING = palette.warning();
        DANGER = palette.danger();

        BG = NIGHT;
        PAPER = NIGHT;
        PAPER_LIGHT = SURFACE;
        PAPER_DEEP = SURFACE_RAISED;
        INK = BONE;
        INK_SOFT = BONE_SOFT;
        CARD_TOP = SURFACE;
        CARD_BOTTOM = SURFACE;
        CARD_INNER = CANVAS;
        BORDER = LINE;
        BORDER_SOFT = LINE_SOFT;
        TEXT = BONE;
        MINT = GREEN;
        SUCCESS = GREEN;
    }

    private static void applyUiDefaults() {
        UIManager.put("defaultFont", FONT);
        UIManager.put("Panel.background", BG);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.arc", 4);
        UIManager.put("Component.arc", 4);
        UIManager.put("TextComponent.arc", 4);
        UIManager.put("Button.background", PAPER_LIGHT);
        UIManager.put("Button.foreground", INK);
        UIManager.put("Button.hoverBackground", PAPER_DEEP);
        UIManager.put("Button.pressedBackground", LINE_SOFT);
        UIManager.put("Button.selectedBackground", ACCENT_SOFT);
        UIManager.put("Button.selectedForeground", INK);
        UIManager.put("Button.borderColor", LINE);
        UIManager.put("Button.disabledBackground", NIGHT);
        UIManager.put("Button.disabledText", FAINT);
        UIManager.put("Button.focusedBorderColor", BONE);
        UIManager.put("Component.focusColor", BONE);
        UIManager.put("Component.borderColor", LINE);
        UIManager.put("Component.disabledBorderColor", LINE_SOFT);
        UIManager.put("Slider.thumbColor", BONE);
        UIManager.put("Slider.trackColor", LINE);
        UIManager.put("Slider.thumbWidth", 12);
        UIManager.put("Slider.trackWidth", 2);
        UIManager.put("Slider.focusColor", ACCENT);
        UIManager.put("ToolTip.background", PAPER_DEEP);
        UIManager.put("ToolTip.foreground", BONE);
        UIManager.put("ToolTip.borderColor", LINE);

        UIManager.put("TitlePane.background", SURFACE);
        UIManager.put("TitlePane.inactiveBackground", SURFACE);
        UIManager.put("TitlePane.foreground", BONE_SOFT);
        UIManager.put("TitlePane.inactiveForeground", FAINT);
        UIManager.put("TitlePane.borderColor", LINE);
        UIManager.put("TitlePane.font", font(Font.BOLD, 12.5f));
        UIManager.put("TitlePane.centerTitle", true);
        UIManager.put("TitlePane.showIcon", false);
        UIManager.put("TitlePane.showIconInDialogs", false);
        UIManager.put("TitlePane.unifiedBackground", false);
        UIManager.put("TitlePane.titleMargins", new Insets(0, 12, 0, 12));
        UIManager.put("TitlePane.buttonSize", new Dimension(38, 34));
        UIManager.put("TitlePane.buttonArc", 999);
        UIManager.put("TitlePane.buttonsGap", 6);
        UIManager.put("TitlePane.buttonsMargins", new Insets(0, 10, 0, 10));
        UIManager.put("TitlePane.buttonHoverBackground", PAPER_DEEP);
        UIManager.put("TitlePane.buttonPressedBackground", LINE_SOFT);
        UIManager.put("TitlePane.closeHoverBackground", DANGER);
        UIManager.put("TitlePane.closePressedBackground", ACCENT_SOFT);
        UIManager.put("TitlePane.closeHoverForeground", BONE);
        UIManager.put("TitlePane.closePressedForeground", BONE);
    }

    /**
     * Derives a body font at the given style and size.
     *
     * @param style the font style, such as {@link Font#BOLD}
     * @param size the base size in points
     * @return the derived font
     */
    public static Font font(int style, float size) {
        return FONT.deriveFont(style, size + TYPE_STEP);
    }

    /**
     * Derives a monospace font at the given style and size.
     *
     * @param style the font style, such as {@link Font#PLAIN}
     * @param size the base size in points
     * @return the derived font
     */
    public static Font mono(int style, float size) {
        return MONO.deriveFont(style, size + TYPE_STEP);
    }

    /**
     * Returns the same color with the given alpha channel.
     *
     * @param color the source color
     * @param alpha the alpha channel, from 0 to 255
     * @return the translucent color
     */
    public static Color alpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    /**
     * Interpolates between two colors.
     *
     * @param from the start color
     * @param to the end color
     * @param amount the blend amount, clamped to {@code [0, 1]}
     * @return the blended color
     */
    public static Color blend(Color from, Color to, float amount) {
        float clamped = Math.clamp(amount, 0f, 1f);
        return new Color(
            Math.round(from.getRed() + (to.getRed() - from.getRed()) * clamped),
            Math.round(from.getGreen() + (to.getGreen() - from.getGreen()) * clamped),
            Math.round(from.getBlue() + (to.getBlue() - from.getBlue()) * clamped),
            Math.round(from.getAlpha() + (to.getAlpha() - from.getAlpha()) * clamped)
        );
    }

    private static String pickFamily(String... preferred) {
        String[] available = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();

        for (String candidate : preferred) {
            if (Arrays.asList(available).contains(candidate)) {
                return candidate;
            }
        }

        return preferred[preferred.length - 1];
    }
}
