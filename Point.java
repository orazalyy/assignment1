public class Point {
    private double Xaxis;
    private double Yaxis;

    public Point(double x, double y) {
        Xaxis = x;
        Yaxis = y;
    }
    public double getX() { return Xaxis; }
    public double getY() { return Yaxis; }

    public void setX(double x) { Xaxis = x; }
    public void setY(double y) { Yaxis = y; }

    public double Distance(Point dest){
        double dx = dest.Xaxis - this.Xaxis;
        double dy = dest.Yaxis - this.Yaxis;
        return Math.sqrt(dx * dx + dy * dy);
    }



}
