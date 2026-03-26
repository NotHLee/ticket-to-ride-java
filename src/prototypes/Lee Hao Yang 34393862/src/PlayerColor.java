import java.awt.Color;

public enum PlayerColor {
    BLUE(new Color(30, 100, 220)),
    RED(new Color(210, 40, 40)),
    GREEN(new Color(40, 160, 80)),
    YELLOW(new Color(220, 180, 0)),
    BLACK(new Color(40, 40, 40));

    private final Color awt;

    PlayerColor(Color awt) {
        this.awt = awt;
    }

    public Color getAwt() {
        return awt;
    }

    public String display() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}