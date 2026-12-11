public class Shape {
    Point[] arr = new Point[100];
    int count = 0;
    void addPoint(Point point){
        arr[count] = point;
        count ++;
    }

    double getPerimeter(){
        double res = 0.0;
        for (int i = 0; i < count; i++) {
            Point next = arr[(i + 1) % count];
            res += arr[i].Distance(next);
        }
        return res;
    }
    double MaxLen(){
        double res = 0.0;
        for (int i = 0; i < count; i++) {
            Point next = arr[(i + 1) % count];
            double d = arr[i].Distance(next);
            if (d > res) {
                res = d;
            }
        }
        return res;
    }

    double Avg(){
        return getPerimeter() / count;
    }


}
