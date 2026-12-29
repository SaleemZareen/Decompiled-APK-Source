package com.github.mikephil.charting.data;

import b.c.a.a.f.b.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ChartData.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<T extends b.c.a.a.f.b.d<? extends Entry>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected float f4410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected float f4411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f4412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f4413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float f4414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float f4415f;
    protected float g;
    protected float h;
    protected List<T> i;

    public g() {
        this.f4410a = -3.4028235E38f;
        this.f4411b = Float.MAX_VALUE;
        this.f4412c = -3.4028235E38f;
        this.f4413d = Float.MAX_VALUE;
        this.f4414e = -3.4028235E38f;
        this.f4415f = Float.MAX_VALUE;
        this.g = -3.4028235E38f;
        this.h = Float.MAX_VALUE;
        this.i = new ArrayList();
    }

    private List<T> a(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            arrayList.add(t);
        }
        return arrayList;
    }

    protected void b() {
        List<T> list = this.i;
        if (list == null) {
            return;
        }
        this.f4410a = -3.4028235E38f;
        this.f4411b = Float.MAX_VALUE;
        this.f4412c = -3.4028235E38f;
        this.f4413d = Float.MAX_VALUE;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
        this.f4414e = -3.4028235E38f;
        this.f4415f = Float.MAX_VALUE;
        this.g = -3.4028235E38f;
        this.h = Float.MAX_VALUE;
        b.c.a.a.f.b.d dVarJ = j(this.i);
        if (dVarJ != null) {
            this.f4414e = dVarJ.q();
            this.f4415f = dVarJ.R();
            for (T t : this.i) {
                if (t.a0() == b.c.a.a.c.i.a.LEFT) {
                    if (t.R() < this.f4415f) {
                        this.f4415f = t.R();
                    }
                    if (t.q() > this.f4414e) {
                        this.f4414e = t.q();
                    }
                }
            }
        }
        b.c.a.a.f.b.d dVarK = k(this.i);
        if (dVarK != null) {
            this.g = dVarK.q();
            this.h = dVarK.R();
            for (T t2 : this.i) {
                if (t2.a0() == b.c.a.a.c.i.a.RIGHT) {
                    if (t2.R() < this.h) {
                        this.h = t2.R();
                    }
                    if (t2.q() > this.g) {
                        this.g = t2.q();
                    }
                }
            }
        }
    }

    protected void c(T t) {
        if (this.f4410a < t.q()) {
            this.f4410a = t.q();
        }
        if (this.f4411b > t.R()) {
            this.f4411b = t.R();
        }
        if (this.f4412c < t.P()) {
            this.f4412c = t.P();
        }
        if (this.f4413d > t.n()) {
            this.f4413d = t.n();
        }
        if (t.a0() == b.c.a.a.c.i.a.LEFT) {
            if (this.f4414e < t.q()) {
                this.f4414e = t.q();
            }
            if (this.f4415f > t.R()) {
                this.f4415f = t.R();
                return;
            }
            return;
        }
        if (this.g < t.q()) {
            this.g = t.q();
        }
        if (this.h > t.R()) {
            this.h = t.R();
        }
    }

    public void d(float f2, float f3) {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().F(f2, f3);
        }
        b();
    }

    public T e(int i) {
        List<T> list = this.i;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.i.get(i);
    }

    public int f() {
        List<T> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<T> g() {
        return this.i;
    }

    public int h() {
        Iterator<T> it = this.i.iterator();
        int iE0 = 0;
        while (it.hasNext()) {
            iE0 += it.next().e0();
        }
        return iE0;
    }

    public Entry i(b.c.a.a.e.c cVar) {
        if (cVar.c() >= this.i.size()) {
            return null;
        }
        return this.i.get(cVar.c()).D(cVar.g(), cVar.i());
    }

    protected T j(List<T> list) {
        for (T t : list) {
            if (t.a0() == b.c.a.a.c.i.a.LEFT) {
                return t;
            }
        }
        return null;
    }

    public T k(List<T> list) {
        for (T t : list) {
            if (t.a0() == b.c.a.a.c.i.a.RIGHT) {
                return t;
            }
        }
        return null;
    }

    public T l() {
        List<T> list = this.i;
        if (list == null || list.isEmpty()) {
            return null;
        }
        T t = this.i.get(0);
        for (T t2 : this.i) {
            if (t2.e0() > t.e0()) {
                t = t2;
            }
        }
        return t;
    }

    public float m() {
        return this.f4412c;
    }

    public float n() {
        return this.f4413d;
    }

    public float o() {
        return this.f4410a;
    }

    public float p(b.c.a.a.c.i.a aVar) {
        if (aVar == b.c.a.a.c.i.a.LEFT) {
            float f2 = this.f4414e;
            return f2 == -3.4028235E38f ? this.g : f2;
        }
        float f3 = this.g;
        return f3 == -3.4028235E38f ? this.f4414e : f3;
    }

    public float q() {
        return this.f4411b;
    }

    public float r(b.c.a.a.c.i.a aVar) {
        if (aVar == b.c.a.a.c.i.a.LEFT) {
            float f2 = this.f4415f;
            return f2 == Float.MAX_VALUE ? this.h : f2;
        }
        float f3 = this.h;
        return f3 == Float.MAX_VALUE ? this.f4415f : f3;
    }

    public void s() {
        b();
    }

    public void t(boolean z) {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().c0(z);
        }
    }

    public void u(b.c.a.a.d.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().t(dVar);
        }
    }

    public void v(float f2) {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().u(f2);
        }
    }

    public g(T... tArr) {
        this.f4410a = -3.4028235E38f;
        this.f4411b = Float.MAX_VALUE;
        this.f4412c = -3.4028235E38f;
        this.f4413d = Float.MAX_VALUE;
        this.f4414e = -3.4028235E38f;
        this.f4415f = Float.MAX_VALUE;
        this.g = -3.4028235E38f;
        this.h = Float.MAX_VALUE;
        this.i = a(tArr);
        s();
    }

    public g(List<T> list) {
        this.f4410a = -3.4028235E38f;
        this.f4411b = Float.MAX_VALUE;
        this.f4412c = -3.4028235E38f;
        this.f4413d = Float.MAX_VALUE;
        this.f4414e = -3.4028235E38f;
        this.f4415f = Float.MAX_VALUE;
        this.g = -3.4028235E38f;
        this.h = Float.MAX_VALUE;
        this.i = list;
        s();
    }
}
