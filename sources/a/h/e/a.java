package a.h.e;

import android.graphics.Color;

/* JADX INFO: compiled from: ColorUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<double[]> f321a = new ThreadLocal<>();

    public static void a(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d2 = i;
        Double.isNaN(d2);
        double d3 = d2 / 255.0d;
        double dPow = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = i2;
        Double.isNaN(d4);
        double d5 = d4 / 255.0d;
        double dPow2 = d5 < 0.04045d ? d5 / 12.92d : Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
        double d6 = i3;
        Double.isNaN(d6);
        double d7 = d6 / 255.0d;
        double dPow3 = d7 < 0.04045d ? d7 / 12.92d : Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    public static double b(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
        }
        if (Color.alpha(i) < 255) {
            i = f(i, i2);
        }
        double dC = c(i) + 0.05d;
        double dC2 = c(i2) + 0.05d;
        return Math.max(dC, dC2) / Math.min(dC, dC2);
    }

    public static double c(int i) {
        double[] dArrH = h();
        d(i, dArrH);
        return dArrH[1] / 100.0d;
    }

    public static void d(int i, double[] dArr) {
        a(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    private static int e(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    public static int f(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int iE = e(iAlpha2, iAlpha);
        return Color.argb(iE, g(Color.red(i), iAlpha2, Color.red(i2), iAlpha, iE), g(Color.green(i), iAlpha2, Color.green(i2), iAlpha, iE), g(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, iE));
    }

    private static int g(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    private static double[] h() {
        ThreadLocal<double[]> threadLocal = f321a;
        double[] dArr = threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    public static int i(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i2 << 24);
    }
}
