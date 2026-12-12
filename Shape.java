import java.util.ArrayList;
public class Shape {
    //Point[] arr = new Point[100];
    private ArrayList<Point> points = new ArrayList<>();

    void addPoint(Point point){
        points.add(point);
    }

    double getPerimeter(){
        double res = 0.0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            res += points.get(i).Distance(next);
        }
        return res;
    }
    double MaxLen() {
        double res = 0.0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            double d = points.get(i).Distance(next);
            if (d > res) {
                res = d;
            }
        }
        return res;
    }

    double Avg() {
        return getPerimeter() / points.size();
    }


}
