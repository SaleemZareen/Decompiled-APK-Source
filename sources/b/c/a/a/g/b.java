package b.c.a.a.g;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.github.mikephil.charting.charts.b;

/* JADX INFO: compiled from: ChartTouchListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends com.github.mikephil.charting.charts.b<?>> extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected a f2215f = a.NONE;
    protected int g = 0;
    protected b.c.a.a.e.c h;
    protected GestureDetector i;
    protected T j;

    /* JADX INFO: compiled from: ChartTouchListener.java */
    public enum a {
        NONE,
        DRAG,
        X_ZOOM,
        Y_ZOOM,
        PINCH_ZOOM,
        ROTATE,
        SINGLE_TAP,
        DOUBLE_TAP,
        LONG_PRESS,
        FLING
    }

    public b(T t) {
        this.j = t;
        this.i = new GestureDetector(t.getContext(), this);
    }

    protected static float a(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f3;
        float f7 = f4 - f5;
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    public void b(MotionEvent motionEvent) {
        c onChartGestureListener = this.j.getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.g(motionEvent, this.f2215f);
        }
    }

    protected void c(b.c.a.a.e.c cVar, MotionEvent motionEvent) {
        if (cVar == null || cVar.a(this.h)) {
            this.j.m(null, true);
            this.h = null;
        } else {
            this.j.m(cVar, true);
            this.h = cVar;
        }
    }

    public void d(b.c.a.a.e.c cVar) {
        this.h = cVar;
    }

    public void e(MotionEvent motionEvent) {
        c onChartGestureListener = this.j.getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.a(motionEvent, this.f2215f);
        }
    }
}
