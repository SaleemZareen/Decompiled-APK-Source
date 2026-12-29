package com.github.mikephil.charting.data;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseDataSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e<T extends Entry> implements b.c.a.a.f.b.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected List<Integer> f4403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<Integer> f4404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected b.c.a.a.c.i.a f4406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f4407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient b.c.a.a.d.d f4408f;
    protected Typeface g;
    private b.c.a.a.c.e.c h;
    private float i;
    private float j;
    private DashPathEffect k;
    protected boolean l;
    protected boolean m;
    protected b.c.a.a.i.e n;
    protected float o;
    protected boolean p;

    public e() {
        this.f4403a = null;
        this.f4404b = null;
        this.f4405c = "DataSet";
        this.f4406d = b.c.a.a.c.i.a.LEFT;
        this.f4407e = true;
        this.h = b.c.a.a.c.e.c.DEFAULT;
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.k = null;
        this.l = true;
        this.m = true;
        this.n = new b.c.a.a.i.e();
        this.o = 17.0f;
        this.p = true;
        this.f4403a = new ArrayList();
        this.f4404b = new ArrayList();
        this.f4403a.add(Integer.valueOf(Color.rgb(140, 234, 255)));
        this.f4404b.add(-16777216);
    }

    @Override // b.c.a.a.f.b.d
    public DashPathEffect C() {
        return this.k;
    }

    @Override // b.c.a.a.f.b.d
    public boolean H() {
        return this.m;
    }

    @Override // b.c.a.a.f.b.d
    public b.c.a.a.c.e.c I() {
        return this.h;
    }

    @Override // b.c.a.a.f.b.d
    public String N() {
        return this.f4405c;
    }

    @Override // b.c.a.a.f.b.d
    public boolean V() {
        return this.l;
    }

    @Override // b.c.a.a.f.b.d
    public b.c.a.a.c.i.a a0() {
        return this.f4406d;
    }

    @Override // b.c.a.a.f.b.d
    public float b0() {
        return this.o;
    }

    @Override // b.c.a.a.f.b.d
    public void c0(boolean z) {
        this.l = z;
    }

    @Override // b.c.a.a.f.b.d
    public b.c.a.a.d.d d0() {
        return g() ? b.c.a.a.i.i.j() : this.f4408f;
    }

    @Override // b.c.a.a.f.b.d
    public Typeface e() {
        return this.g;
    }

    @Override // b.c.a.a.f.b.d
    public b.c.a.a.i.e f0() {
        return this.n;
    }

    @Override // b.c.a.a.f.b.d
    public boolean g() {
        return this.f4408f == null;
    }

    @Override // b.c.a.a.f.b.d
    public int h0() {
        return this.f4403a.get(0).intValue();
    }

    @Override // b.c.a.a.f.b.d
    public boolean i0() {
        return this.f4407e;
    }

    @Override // b.c.a.a.f.b.d
    public boolean isVisible() {
        return this.p;
    }

    @Override // b.c.a.a.f.b.d
    public float k0() {
        return this.j;
    }

    @Override // b.c.a.a.f.b.d
    public int p(int i) {
        List<Integer> list = this.f4404b;
        return list.get(i % list.size()).intValue();
    }

    @Override // b.c.a.a.f.b.d
    public float p0() {
        return this.i;
    }

    @Override // b.c.a.a.f.b.d
    public int r0(int i) {
        List<Integer> list = this.f4403a;
        return list.get(i % list.size()).intValue();
    }

    public void s0() {
        K();
    }

    @Override // b.c.a.a.f.b.d
    public void t(b.c.a.a.d.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f4408f = dVar;
    }

    public void t0(int... iArr) {
        this.f4403a = b.c.a.a.i.a.b(iArr);
    }

    @Override // b.c.a.a.f.b.d
    public void u(float f2) {
        this.o = b.c.a.a.i.i.e(f2);
    }

    public void u0(boolean z) {
        this.m = z;
    }

    @Override // b.c.a.a.f.b.d
    public List<Integer> x() {
        return this.f4403a;
    }

    public e(String str) {
        this();
        this.f4405c = str;
    }
}
