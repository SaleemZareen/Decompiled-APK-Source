package com.jbs.hk.c.chart;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: C4078c.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10138f;
    private ArrayList<b> g;
    private float h;
    private float i;
    private float j;
    private float k;
    private float l;
    private boolean m;
    private com.jbs.hk.c.chart.m.a n;
    private int o;

    public f(Context context, com.jbs.hk.c.chart.m.a aVar) {
        super(context);
        this.m = true;
        this.o = -1;
        this.n = aVar;
    }

    private float a(float f2, float f3) {
        return Math.abs(((float) Math.toDegrees((float) Math.atan2(f2 - this.h, f3 - this.i))) - 270.0f) - 180.0f;
    }

    private void b() {
        this.m = false;
        int width = getWidth();
        int height = getHeight();
        this.h = width / 2;
        this.i = height / 2;
    }

    private void c(int i) {
        if (i == -1 || this.g.get(i).j() || this.o == i) {
            return;
        }
        this.o = i;
        this.g.get(i).d(true);
        this.n.b(this.o);
    }

    private void d(MotionEvent motionEvent) {
        c(e(motionEvent.getX(), motionEvent.getY()));
    }

    private int e(float f2, float f3) {
        float fA = a(f2, f3);
        boolean zH = h(f2, f3);
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.g.get(i);
            float fH = bVar.h();
            float f4 = bVar.f();
            if (zH) {
                if (fH <= fA && fA <= f4) {
                    return i;
                }
            } else if (Math.abs(((fH + f4) / 2.0f) - fA) <= this.l) {
                return i;
            }
        }
        return -1;
    }

    private void f() {
        int i = this.o;
        if (i == -1 || !this.g.get(i).j()) {
            return;
        }
        this.g.get(this.o).d(false);
        this.n.a(this.o);
        this.o = -1;
    }

    private void g(MotionEvent motionEvent) {
        int iE = e(motionEvent.getX(), motionEvent.getY());
        if (iE != this.o) {
            f();
        }
        if (iE != -1) {
            c(iE);
        }
    }

    private boolean h(float f2, float f3) {
        double dHypot = Math.hypot(f2 - this.h, f3 - this.i);
        return dHypot <= ((double) this.j) && dHypot >= ((double) this.k);
    }

    public void i(float f2, float f3, float f4) {
        this.j = f3;
        this.k = f2;
        this.l = f4;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m) {
            b();
        }
        int action = motionEvent.getAction();
        this.f10138f = action;
        if (action == 0) {
            d(motionEvent);
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                g(motionEvent);
                return true;
            }
            if (action != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        f();
        return true;
    }

    public void setData(ArrayList<b> arrayList) {
        this.g = arrayList;
    }
}
