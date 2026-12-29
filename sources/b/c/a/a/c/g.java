package b.c.a.a.c;

import android.graphics.DashPathEffect;
import android.graphics.Paint;

/* JADX INFO: compiled from: LimitLine.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends b {
    private float g;
    private float h;
    private int i;
    private Paint.Style j;
    private String k;
    private DashPathEffect l;
    private a m;

    /* JADX INFO: compiled from: LimitLine.java */
    public enum a {
        LEFT_TOP,
        LEFT_BOTTOM,
        RIGHT_TOP,
        RIGHT_BOTTOM
    }

    public DashPathEffect i() {
        return this.l;
    }

    public String j() {
        return this.k;
    }

    public a k() {
        return this.m;
    }

    public float l() {
        return this.g;
    }

    public int m() {
        return this.i;
    }

    public float n() {
        return this.h;
    }

    public Paint.Style o() {
        return this.j;
    }
}
