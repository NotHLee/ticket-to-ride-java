package board;

public class RouteScore {
    public static int getRouteScore(Route route) {
        return switch (route.getLength()){
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 7;
            case 5 -> 10;
            case 6 -> 15;
            default -> 0;
        };
    }
}
