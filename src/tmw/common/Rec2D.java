package tmw.common;

public class Rec2D {

    private final P2d upperLeftPoint;
    private final P2d lowerRightPoint;
    private final P2d upperRightPoint;
    private final P2d lowerLeftPoint;
    private final Dim2D dimension;

    public Rec2D(P2d upperLeftPoint, P2d lowerRightPoint) {
        this.upperLeftPoint = upperLeftPoint;
        this.lowerRightPoint = lowerRightPoint;
        this.dimension = new Dim2D(Math.abs(this.lowerRightPoint.getX() - this.upperLeftPoint.getX()),
                Math.abs(this.lowerRightPoint.getY() - this.upperLeftPoint.getY()));
        this.upperRightPoint = new P2d(this.lowerRightPoint.getX(), this.upperLeftPoint.getY());
        this.lowerLeftPoint = new P2d(this.upperLeftPoint.getX(), this.lowerRightPoint.getY());
    }

    public Rec2D(P2d upperLeftPoint, double width, double height) {
        this(upperLeftPoint, new P2d(upperLeftPoint.getX() + width, upperLeftPoint.getY() + height));
    }

    public double getMinX() {
        return this.upperLeftPoint.getX();
    }

    public double getMinY() {
        return this.upperLeftPoint.getY();
    }

    public double getMaxX() {
        return this.lowerRightPoint.getX();
    }

    public double getMaxY() {
        return this.lowerRightPoint.getY();
    }

    public P2d getUpperLeftPoint() {
        return upperLeftPoint;
    }

    public P2d getLowerRightPoint() {
        return lowerRightPoint;
    }

    public P2d getUpperRightPoint() {
        return upperRightPoint;
    }

    public P2d getLowerLeftPoint() {
        return lowerLeftPoint;
    }

    public double getWidth() {
        return this.dimension.getWidth();
    }

    public double getHeight() {
        return this.dimension.getHeight();
    }

    public boolean isIn(final P2d point) {
        if (point.getX() >= upperLeftPoint.getX() && point.getX() <= upperRightPoint.getX()
                && point.getY() >= upperLeftPoint.getY() && point.getY() <= lowerLeftPoint.getY()) {
            return true;
        }
        return false;
    }

    public boolean intersects(Rec2D rectangle) {

        if (this.isIn(rectangle.getUpperLeftPoint()) || this.isIn(rectangle.getUpperRightPoint())
                || this.isIn(rectangle.getLowerRightPoint()) || this.isIn(rectangle.getLowerLeftPoint())) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(getWidth());
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((lowerLeftPoint == null) ? 0 : lowerLeftPoint.hashCode());
        result = prime * result + ((lowerRightPoint == null) ? 0 : lowerRightPoint.hashCode());
        result = prime * result + ((upperLeftPoint == null) ? 0 : upperLeftPoint.hashCode());
        result = prime * result + ((upperRightPoint == null) ? 0 : upperRightPoint.hashCode());
        temp = Double.doubleToLongBits(getHeight());
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Rec2D other = (Rec2D) obj;
        return (this.upperLeftPoint.equals(other.upperLeftPoint) && this.upperRightPoint.equals(other.upperRightPoint)
                && this.lowerLeftPoint.equals(other.lowerLeftPoint)
                && this.lowerRightPoint.equals(other.lowerRightPoint));
        // return (this.getWidth() == other.getWidth() && this.getHeight() ==
        // other.getHeight());
    }

    public String toString() {
        return "rec" + this.upperLeftPoint.toString() + this.upperRightPoint.toString()
                + this.lowerRightPoint.toString() + this.lowerLeftPoint.toString();
    }

}
