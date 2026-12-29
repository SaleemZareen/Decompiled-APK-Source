package b.c.a.a.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.volley.o.k;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static DisplayMetrics f2265a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2266b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f2267c = 8000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f2268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Rect f2269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Paint.FontMetrics f2270f;
    private static Rect g;
    private static b.c.a.a.d.d h;
    private static Rect i;
    private static Rect j;
    private static Paint.FontMetrics k;

    static {
        Double.longBitsToDouble(1L);
        f2268d = Float.intBitsToFloat(1);
        f2269e = new Rect();
        f2270f = new Paint.FontMetrics();
        g = new Rect();
        h = h();
        i = new Rect();
        j = new Rect();
        k = new Paint.FontMetrics();
    }

    public static int a(Paint paint, String str) {
        Rect rect = f2269e;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    public static b b(Paint paint, String str) {
        b bVarB = b.b(0.0f, 0.0f);
        c(paint, str, bVarB);
        return bVarB;
    }

    public static void c(Paint paint, String str, b bVar) {
        Rect rect = g;
        rect.set(0, 0, 0, 0);
        paint.getTextBounds(str, 0, str.length(), rect);
        bVar.f2244c = rect.width();
        bVar.f2245d = rect.height();
    }

    public static int d(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    public static float e(float f2) {
        DisplayMetrics displayMetrics = f2265a;
        if (displayMetrics != null) {
            return f2 * displayMetrics.density;
        }
        Log.e("MPChartLib-Utils", "Utils NOT INITIALIZED. You need to call Utils.init(...) at least once before calling Utils.convertDpToPixel(...). Otherwise conversion does not take place.");
        return f2;
    }

    public static void f(Canvas canvas, Drawable drawable, int i2, int i3, int i4, int i5) {
        e eVarB = e.b();
        eVarB.f2250c = i2 - (i4 / 2);
        eVarB.f2251d = i3 - (i5 / 2);
        drawable.copyBounds(i);
        Rect rect = i;
        int i6 = rect.left;
        int i7 = rect.top;
        drawable.setBounds(i6, i7, i6 + i4, i4 + i7);
        int iSave = canvas.save();
        canvas.translate(eVarB.f2250c, eVarB.f2251d);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public static void g(Canvas canvas, String str, float f2, float f3, Paint paint, e eVar, float f4) {
        float fontMetrics = paint.getFontMetrics(k);
        paint.getTextBounds(str, 0, str.length(), j);
        float fWidth = 0.0f - j.left;
        float f5 = (-k.ascent) + 0.0f;
        Paint.Align textAlign = paint.getTextAlign();
        paint.setTextAlign(Paint.Align.LEFT);
        if (f4 != 0.0f) {
            float fWidth2 = fWidth - (j.width() * 0.5f);
            float f6 = f5 - (fontMetrics * 0.5f);
            if (eVar.f2250c != 0.5f || eVar.f2251d != 0.5f) {
                b bVarT = t(j.width(), fontMetrics, f4);
                f2 -= bVarT.f2244c * (eVar.f2250c - 0.5f);
                f3 -= bVarT.f2245d * (eVar.f2251d - 0.5f);
                b.c(bVarT);
            }
            canvas.save();
            canvas.translate(f2, f3);
            canvas.rotate(f4);
            canvas.drawText(str, fWidth2, f6, paint);
            canvas.restore();
        } else {
            if (eVar.f2250c != 0.0f || eVar.f2251d != 0.0f) {
                fWidth -= j.width() * eVar.f2250c;
                f5 -= fontMetrics * eVar.f2251d;
            }
            canvas.drawText(str, fWidth + f2, f5 + f3, paint);
        }
        paint.setTextAlign(textAlign);
    }

    private static b.c.a.a.d.d h() {
        return new b.c.a.a.d.b(1);
    }

    public static int i(float f2) {
        float fY = y(f2);
        if (Float.isInfinite(fY)) {
            return 0;
        }
        return ((int) Math.ceil(-Math.log10(fY))) + 2;
    }

    public static b.c.a.a.d.d j() {
        return h;
    }

    public static float k(Paint paint) {
        return l(paint, f2270f);
    }

    public static float l(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return fontMetrics.descent - fontMetrics.ascent;
    }

    public static float m(Paint paint) {
        return n(paint, f2270f);
    }

    public static float n(Paint paint, Paint.FontMetrics fontMetrics) {
        paint.getFontMetrics(fontMetrics);
        return (fontMetrics.ascent - fontMetrics.top) + fontMetrics.bottom;
    }

    public static int o() {
        return f2267c;
    }

    public static int p() {
        return f2266b;
    }

    public static float q(float f2) {
        while (f2 < 0.0f) {
            f2 += 360.0f;
        }
        return f2 % 360.0f;
    }

    public static void r(e eVar, float f2, float f3, e eVar2) {
        double d2 = eVar.f2250c;
        double d3 = f2;
        double d4 = f3;
        double dCos = Math.cos(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d2);
        eVar2.f2250c = (float) (d2 + (dCos * d3));
        double d5 = eVar.f2251d;
        double dSin = Math.sin(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d5);
        eVar2.f2251d = (float) (d5 + (d3 * dSin));
    }

    public static int s() {
        return Build.VERSION.SDK_INT;
    }

    public static b t(float f2, float f3, float f4) {
        return u(f2, f3, f4 * 0.017453292f);
    }

    public static b u(float f2, float f3, float f4) {
        double d2 = f4;
        return b.b(Math.abs(((float) Math.cos(d2)) * f2) + Math.abs(((float) Math.sin(d2)) * f3), Math.abs(f2 * ((float) Math.sin(d2))) + Math.abs(f3 * ((float) Math.cos(d2))));
    }

    public static void v(Context context) {
        if (context == null) {
            f2266b = ViewConfiguration.getMinimumFlingVelocity();
            f2267c = ViewConfiguration.getMaximumFlingVelocity();
            Log.e("MPChartLib-Utils", "Utils.init(...) PROVIDED CONTEXT OBJECT IS NULL");
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            f2266b = viewConfiguration.getScaledMinimumFlingVelocity();
            f2267c = viewConfiguration.getScaledMaximumFlingVelocity();
            f2265a = context.getResources().getDisplayMetrics();
        }
    }

    public static double w(double d2) {
        if (d2 == Double.POSITIVE_INFINITY) {
            return d2;
        }
        double d3 = d2 + 0.0d;
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d3) + (d3 >= 0.0d ? 1L : -1L));
    }

    @SuppressLint({"NewApi"})
    public static void x(View view) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.postInvalidateOnAnimation();
        } else {
            view.postInvalidateDelayed(10L);
        }
    }

    public static float y(double d2) {
        if (Double.isInfinite(d2) || Double.isNaN(d2) || d2 == 0.0d) {
            return 0.0f;
        }
        float fPow = (float) Math.pow(10.0d, 1 - ((int) Math.ceil((float) Math.log10(d2 < 0.0d ? -d2 : d2))));
        double d3 = fPow;
        Double.isNaN(d3);
        return Math.round(d2 * d3) / fPow;
    }

    public static void z(MotionEvent motionEvent, VelocityTracker velocityTracker) {
        velocityTracker.computeCurrentVelocity(k.DEFAULT_IMAGE_TIMEOUT_MS, f2267c);
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float xVelocity = velocityTracker.getXVelocity(pointerId);
        float yVelocity = velocityTracker.getYVelocity(pointerId);
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            if (i2 != actionIndex) {
                int pointerId2 = motionEvent.getPointerId(i2);
                if ((velocityTracker.getXVelocity(pointerId2) * xVelocity) + (velocityTracker.getYVelocity(pointerId2) * yVelocity) < 0.0f) {
                    velocityTracker.clear();
                    return;
                }
            }
        }
    }
}
