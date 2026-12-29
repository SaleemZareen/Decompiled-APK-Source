package b.c.a.a.g;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import b.c.a.a.i.i;
import java.util.ArrayList;

/* JADX INFO: compiled from: PieRadarChartTouchListener.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends b<com.github.mikephil.charting.charts.c<?>> {
    private b.c.a.a.i.e k;
    private float l;
    private ArrayList<a> m;
    private long n;
    private float o;

    /* JADX INFO: compiled from: PieRadarChartTouchListener.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2218b;

        public a(f fVar, long j, float f2) {
            this.f2217a = j;
            this.f2218b = f2;
        }
    }

    public f(com.github.mikephil.charting.charts.c<?> cVar) {
        super(cVar);
        this.k = b.c.a.a.i.e.c(0.0f, 0.0f);
        this.l = 0.0f;
        this.m = new ArrayList<>();
        this.n = 0L;
        this.o = 0.0f;
    }

    private float f() {
        if (this.m.isEmpty()) {
            return 0.0f;
        }
        a aVar = this.m.get(0);
        ArrayList<a> arrayList = this.m;
        a aVar2 = arrayList.get(arrayList.size() - 1);
        a aVar3 = aVar;
        for (int size = this.m.size() - 1; size >= 0; size--) {
            aVar3 = this.m.get(size);
            if (aVar3.f2218b != aVar2.f2218b) {
                break;
            }
        }
        float f2 = (aVar2.f2217a - aVar.f2217a) / 1000.0f;
        if (f2 == 0.0f) {
            f2 = 0.1f;
        }
        float f3 = aVar2.f2218b;
        float f4 = aVar3.f2218b;
        boolean z = f3 >= f4;
        if (Math.abs(f3 - f4) > 270.0d) {
            z = !z;
        }
        float f5 = aVar2.f2218b;
        float f6 = aVar.f2218b;
        if (f5 - f6 > 180.0d) {
            double d2 = f6;
            Double.isNaN(d2);
            aVar.f2218b = (float) (d2 + 360.0d);
        } else if (f6 - f5 > 180.0d) {
            double d3 = f5;
            Double.isNaN(d3);
            aVar2.f2218b = (float) (d3 + 360.0d);
        }
        float fAbs = Math.abs((aVar2.f2218b - aVar.f2218b) / f2);
        return !z ? -fAbs : fAbs;
    }

    private void h() {
        this.m.clear();
    }

    private void i(float f2, float f3) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.m.add(new a(this, jCurrentAnimationTimeMillis, ((com.github.mikephil.charting.charts.c) this.j).y(f2, f3)));
        for (int size = this.m.size(); size - 2 > 0 && jCurrentAnimationTimeMillis - this.m.get(0).f2217a > 1000; size--) {
            this.m.remove(0);
        }
    }

    public void g() {
        if (this.o == 0.0f) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.o *= ((com.github.mikephil.charting.charts.c) this.j).getDragDecelerationFrictionCoef();
        float f2 = (jCurrentAnimationTimeMillis - this.n) / 1000.0f;
        T t = this.j;
        ((com.github.mikephil.charting.charts.c) t).setRotationAngle(((com.github.mikephil.charting.charts.c) t).getRotationAngle() + (this.o * f2));
        this.n = jCurrentAnimationTimeMillis;
        if (Math.abs(this.o) >= 0.001d) {
            i.x(this.j);
        } else {
            k();
        }
    }

    public void j(float f2, float f3) {
        this.l = ((com.github.mikephil.charting.charts.c) this.j).y(f2, f3) - ((com.github.mikephil.charting.charts.c) this.j).getRawRotationAngle();
    }

    public void k() {
        this.o = 0.0f;
    }

    public void l(float f2, float f3) {
        T t = this.j;
        ((com.github.mikephil.charting.charts.c) t).setRotationAngle(((com.github.mikephil.charting.charts.c) t).y(f2, f3) - this.l);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        this.f2215f = b.a.LONG_PRESS;
        c onChartGestureListener = ((com.github.mikephil.charting.charts.c) this.j).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.h(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f2215f = b.a.SINGLE_TAP;
        c onChartGestureListener = ((com.github.mikephil.charting.charts.c) this.j).getOnChartGestureListener();
        if (onChartGestureListener != null) {
            onChartGestureListener.f(motionEvent);
        }
        if (!((com.github.mikephil.charting.charts.c) this.j).q()) {
            return false;
        }
        c(((com.github.mikephil.charting.charts.c) this.j).k(motionEvent.getX(), motionEvent.getY()), motionEvent);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.i.onTouchEvent(motionEvent) && ((com.github.mikephil.charting.charts.c) this.j).C()) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                e(motionEvent);
                k();
                h();
                if (((com.github.mikephil.charting.charts.c) this.j).o()) {
                    i(x, y);
                }
                j(x, y);
                b.c.a.a.i.e eVar = this.k;
                eVar.f2250c = x;
                eVar.f2251d = y;
            } else if (action == 1) {
                if (((com.github.mikephil.charting.charts.c) this.j).o()) {
                    k();
                    i(x, y);
                    float f2 = f();
                    this.o = f2;
                    if (f2 != 0.0f) {
                        this.n = AnimationUtils.currentAnimationTimeMillis();
                        i.x(this.j);
                    }
                }
                ((com.github.mikephil.charting.charts.c) this.j).j();
                this.g = 0;
                b(motionEvent);
            } else if (action == 2) {
                if (((com.github.mikephil.charting.charts.c) this.j).o()) {
                    i(x, y);
                }
                if (this.g == 0) {
                    b.c.a.a.i.e eVar2 = this.k;
                    if (b.a(x, eVar2.f2250c, y, eVar2.f2251d) > i.e(8.0f)) {
                        this.f2215f = b.a.ROTATE;
                        this.g = 6;
                        ((com.github.mikephil.charting.charts.c) this.j).g();
                    } else if (this.g == 6) {
                        l(x, y);
                        ((com.github.mikephil.charting.charts.c) this.j).invalidate();
                    }
                } else if (this.g == 6) {
                    l(x, y);
                    ((com.github.mikephil.charting.charts.c) this.j).invalidate();
                }
                b(motionEvent);
            }
        }
        return true;
    }
}
