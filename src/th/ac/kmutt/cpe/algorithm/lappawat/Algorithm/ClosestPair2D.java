package th.ac.kmutt.cpe.algorithm.lappawat.Algorithm;

public class ClosestPair2D {
	private static class Point {
		double x, y;
		int idx;
		Point(double x, double y, int idx) { this.x = x; this.y = y; this.idx = idx; }
	}

	private static class Result {
		double dist;
		int i, j;
		Result(double dist, int i, int j) { this.dist = dist; this.i = i; this.j = j; }
	}

	public double findClosestDistance(int[][] points) {
		int n = points.length;
		if (n < 2) return 0.0;
		Point[] pts = new Point[n];
		for (int i = 0; i < n; i++) {
			pts[i] = new Point(points[i][0], points[i][1], i);
		}
		Point[] px = pts.clone();
		Point[] py = pts.clone();
		java.util.Arrays.sort(px, (a,b) -> Double.compare(a.x, b.x));
		java.util.Arrays.sort(py, (a,b) -> Double.compare(a.y, b.y));
		Result r = closest(px, py);
		return r.dist;
	}

	// Keep compatibility with existing main: return indices of closest pair
	public int[] findClosestPair(int[][] points) {
		int n = points.length;
		int[] empty = new int[0];
		if (n < 2) return empty;
		Point[] pts = new Point[n];
		for (int i = 0; i < n; i++) pts[i] = new Point(points[i][0], points[i][1], i);
		Point[] px = pts.clone();
		Point[] py = pts.clone();
		java.util.Arrays.sort(px, (a,b) -> Double.compare(a.x, b.x));
		java.util.Arrays.sort(py, (a,b) -> Double.compare(a.y, b.y));
		Result r = closest(px, py);
		return new int[] { r.i, r.j };
	}

	private Result closest(Point[] px, Point[] py) {
		int n = px.length;
		if (n <= 3) {
			return brute(px);
		}
		int mid = n / 2;
		Point midPoint = px[mid];

		Point[] pxLeft = java.util.Arrays.copyOfRange(px, 0, mid);
		Point[] pxRight = java.util.Arrays.copyOfRange(px, mid, n);

		java.util.List<Point> pyl = new java.util.ArrayList<>();
		java.util.List<Point> pyr = new java.util.ArrayList<>();
		for (Point p : py) {
			if (p.x < midPoint.x || (p.x == midPoint.x && pyl.size() < pxLeft.length)) {
				pyl.add(p);
			} else {
				pyr.add(p);
			}
		}

		Result dl = closest(pxLeft, pyl.toArray(new Point[0]));
		Result dr = closest(pxRight, pyr.toArray(new Point[0]));
		Result dmin = (dl.dist <= dr.dist) ? dl : dr;

		// Build strip
		java.util.List<Point> strip = new java.util.ArrayList<>();
		for (Point p : py) {
			if (Math.abs(p.x - midPoint.x) < dmin.dist) strip.add(p);
		}

		// Check strip for closer pairs (only compare up to next 7 points)
		for (int i = 0; i < strip.size(); i++) {
			for (int j = i+1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < dmin.dist; j++) {
				double dist = distance(strip.get(i), strip.get(j));
				if (dist < dmin.dist) {
					dmin = new Result(dist, strip.get(i).idx, strip.get(j).idx);
				}
			}
		}
		return dmin;
	}

	// Overload to accept py as array for recursion entry
	private Result brute(Point[] pts) {
		double best = Double.POSITIVE_INFINITY;
		int bi = -1, bj = -1;
		for (int i = 0; i < pts.length; i++) {
			for (int j = i+1; j < pts.length; j++) {
				double d = distance(pts[i], pts[j]);
				if (d < best) { best = d; bi = pts[i].idx; bj = pts[j].idx; }
			}
		}
		if (bi == -1) return new Result(0.0, 0, 0);
		return new Result(best, bi, bj);
	}

	private double distance(Point a, Point b) {
		double dx = a.x - b.x;
		double dy = a.y - b.y;
		return Math.hypot(dx, dy);
	}
}