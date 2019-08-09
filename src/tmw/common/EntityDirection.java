package tmw.common;

public enum EntityDirection {

    GOING_UP,

    GOING_DOWN,

    GOING_RIGHT,

    GOING_LEFT;

    public static EntityDirection getDirection(final int index) {
        switch (index) {
        case 0:
            return EntityDirection.GOING_DOWN;

        case 1:
            return EntityDirection.GOING_LEFT;

        case 2:
            return EntityDirection.GOING_UP;

        case 3:
            return EntityDirection.GOING_RIGHT;

        default:
            throw new IllegalArgumentException();
        }
    }

}
