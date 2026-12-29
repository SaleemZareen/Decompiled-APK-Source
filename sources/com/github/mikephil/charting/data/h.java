package com.github.mikephil.charting.data;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: DataSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<T extends Entry> extends e<T> {
    protected List<T> q;
    protected float r;
    protected float s;
    protected float t;
    protected float u;

    /* JADX INFO: compiled from: DataSet.java */
    public enum a {
        UP,
        DOWN,
        CLOSEST
    }

    public h(List<T> list, String str) {
        super(str);
        this.q = null;
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.t = -3.4028235E38f;
        this.u = Float.MAX_VALUE;
        this.q = list;
        if (list == null) {
            this.q = new ArrayList();
        }
        K();
    }

    public String A0() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = new StringBuilder();
        sb.append("DataSet, label: ");
        sb.append(N() == null ? BuildConfig.FLAVOR : N());
        sb.append(", entries: ");
        sb.append(this.q.size());
        sb.append("\n");
        stringBuffer.append(sb.toString());
        return stringBuffer.toString();
    }

    @Override // b.c.a.a.f.b.d
    public T D(float f2, float f3) {
        return (T) o(f2, f3, a.CLOSEST);
    }

    @Override // b.c.a.a.f.b.d
    public void F(float f2, float f3) {
        List<T> list = this.q;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        int iY0 = y0(f3, Float.NaN, a.UP);
        for (int iY1 = y0(f2, Float.NaN, a.DOWN); iY1 <= iY0; iY1++) {
            x0(this.q.get(iY1));
        }
    }

    @Override // b.c.a.a.f.b.d
    public List<T> J(float f2) {
        ArrayList arrayList = new ArrayList();
        int size = this.q.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (size + i) / 2;
            T t = this.q.get(i2);
            if (f2 == t.f()) {
                while (i2 > 0 && this.q.get(i2 - 1).f() == f2) {
                    i2--;
                }
                int size2 = this.q.size();
                while (i2 < size2) {
                    T t2 = this.q.get(i2);
                    if (t2.f() != f2) {
                        break;
                    }
                    arrayList.add(t2);
                    i2++;
                }
                break;
            }
            if (f2 > t.f()) {
                i = i2 + 1;
            } else {
                size = i2 - 1;
            }
        }
        return arrayList;
    }

    @Override // b.c.a.a.f.b.d
    public void K() {
        List<T> list = this.q;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.r = -3.4028235E38f;
        this.s = Float.MAX_VALUE;
        this.t = -3.4028235E38f;
        this.u = Float.MAX_VALUE;
        Iterator<T> it = this.q.iterator();
        while (it.hasNext()) {
            v0(it.next());
        }
    }

    @Override // b.c.a.a.f.b.d
    public float P() {
        return this.t;
    }

    @Override // b.c.a.a.f.b.d
    public float R() {
        return this.s;
    }

    @Override // b.c.a.a.f.b.d
    public int e0() {
        return this.q.size();
    }

    @Override // b.c.a.a.f.b.d
    public T l0(int i) {
        return this.q.get(i);
    }

    @Override // b.c.a.a.f.b.d
    public float n() {
        return this.u;
    }

    @Override // b.c.a.a.f.b.d
    public T o(float f2, float f3, a aVar) {
        int iY0 = y0(f2, f3, aVar);
        if (iY0 > -1) {
            return this.q.get(iY0);
        }
        return null;
    }

    @Override // b.c.a.a.f.b.d
    public float q() {
        return this.r;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(A0());
        for (int i = 0; i < this.q.size(); i++) {
            stringBuffer.append(this.q.get(i).toString() + " ");
        }
        return stringBuffer.toString();
    }

    @Override // b.c.a.a.f.b.d
    public int v(Entry entry) {
        return this.q.indexOf(entry);
    }

    protected abstract void v0(T t);

    protected void w0(T t) {
        if (t.f() < this.u) {
            this.u = t.f();
        }
        if (t.f() > this.t) {
            this.t = t.f();
        }
    }

    protected void x0(T t) {
        if (t.c() < this.s) {
            this.s = t.c();
        }
        if (t.c() > this.r) {
            this.r = t.c();
        }
    }

    public int y0(float f2, float f3, a aVar) {
        int i;
        T t;
        List<T> list = this.q;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int i2 = 0;
        int size = this.q.size() - 1;
        while (i2 < size) {
            int i3 = (i2 + size) / 2;
            float f4 = this.q.get(i3).f() - f2;
            int i4 = i3 + 1;
            float f5 = this.q.get(i4).f() - f2;
            float fAbs = Math.abs(f4);
            float fAbs2 = Math.abs(f5);
            if (fAbs2 >= fAbs) {
                if (fAbs >= fAbs2) {
                    double d2 = f4;
                    if (d2 < 0.0d) {
                        if (d2 < 0.0d) {
                        }
                    }
                }
                size = i3;
            }
            i2 = i4;
        }
        if (size == -1) {
            return size;
        }
        float f6 = this.q.get(size).f();
        if (aVar == a.UP) {
            if (f6 < f2 && size < this.q.size() - 1) {
                size++;
            }
        } else if (aVar == a.DOWN && f6 > f2 && size > 0) {
            size--;
        }
        if (Float.isNaN(f3)) {
            return size;
        }
        while (size > 0 && this.q.get(size - 1).f() == f6) {
            size--;
        }
        float fC = this.q.get(size).c();
        loop2: while (true) {
            i = size;
            do {
                size++;
                if (size >= this.q.size()) {
                    break loop2;
                }
                t = this.q.get(size);
                if (t.f() != f6) {
                    break loop2;
                }
            } while (Math.abs(t.c() - f3) >= Math.abs(fC - f3));
            fC = f3;
        }
        return i;
    }

    public void z0(List<T> list) {
        this.q = list;
        s0();
    }
}
