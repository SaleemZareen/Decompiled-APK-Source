package jxl.biff;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FormattingRecords.java */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {
    private static jxl.common.b g = jxl.common.b.a(a0.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f11625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e0 f11626f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f11623c = new ArrayList(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f11621a = new HashMap(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f11622b = new ArrayList(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11624d = 164;

    public a0(y yVar) {
        this.f11625e = yVar;
    }

    public final void a(t tVar) throws NumFormatRecordsException {
        if (tVar.a() && tVar.n() >= 441) {
            g.e("Format index exceeds Excel maximum - assigning custom number");
            tVar.g(this.f11624d);
            this.f11624d++;
        }
        if (!tVar.a()) {
            tVar.g(this.f11624d);
            this.f11624d++;
        }
        if (this.f11624d > 441) {
            this.f11624d = 441;
            throw new NumFormatRecordsException();
        }
        if (tVar.n() >= this.f11624d) {
            this.f11624d = tVar.n() + 1;
        }
        if (tVar.k()) {
            return;
        }
        this.f11622b.add(tVar);
        this.f11621a.put(new Integer(tVar.n()), tVar);
    }

    public final void b(n0 n0Var) throws NumFormatRecordsException {
        if (!n0Var.a()) {
            n0Var.J(this.f11623c.size(), this, this.f11625e);
            this.f11623c.add(n0Var);
        } else if (n0Var.H() >= this.f11623c.size()) {
            this.f11623c.add(n0Var);
        }
    }

    protected final y c() {
        return this.f11625e;
    }

    z d(int i) {
        return (z) this.f11621a.get(new Integer(i));
    }

    public e0 e() {
        return this.f11626f;
    }

    public c0 f(c0 c0Var, c0 c0Var2) {
        for (n0 n0Var : this.f11623c) {
            if (n0Var.D() >= 164) {
                n0Var.P(c0Var2.a(n0Var.D()));
            }
            n0Var.O(c0Var.a(n0Var.C()));
        }
        ArrayList arrayList = new ArrayList(21);
        c0 c0Var3 = new c0(this.f11623c.size());
        int iMin = Math.min(21, this.f11623c.size());
        for (int i = 0; i < iMin; i++) {
            arrayList.add(this.f11623c.get(i));
            c0Var3.b(i, i);
        }
        if (iMin < 21) {
            g.e("There are less than the expected minimum number of XF records");
            return c0Var3;
        }
        int i2 = 0;
        for (int i3 = 21; i3 < this.f11623c.size(); i3++) {
            n0 n0Var2 = (n0) this.f11623c.get(i3);
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext() && !z) {
                n0 n0Var3 = (n0) it.next();
                if (n0Var3.equals(n0Var2)) {
                    c0Var3.b(i3, c0Var3.a(n0Var3.H()));
                    i2++;
                    z = true;
                }
            }
            if (!z) {
                arrayList.add(n0Var2);
                c0Var3.b(i3, i3 - i2);
            }
        }
        Iterator it2 = this.f11623c.iterator();
        while (it2.hasNext()) {
            ((n0) it2.next()).M(c0Var3);
        }
        this.f11623c = arrayList;
        return c0Var3;
    }

    public c0 g() {
        ArrayList<t> arrayList = new ArrayList();
        c0 c0Var = new c0(this.f11624d);
        int i = 0;
        for (t tVar : this.f11622b) {
            jxl.common.a.a(!tVar.k());
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext() && !z) {
                t tVar2 = (t) it.next();
                if (tVar2.equals(tVar)) {
                    c0Var.b(tVar.n(), c0Var.a(tVar2.n()));
                    i++;
                    z = true;
                }
            }
            if (!z) {
                arrayList.add(tVar);
                if (tVar.n() - i > 441) {
                    g.e("Too many number formats - using default format.");
                }
                c0Var.b(tVar.n(), tVar.n() - i);
            }
        }
        this.f11622b = arrayList;
        for (t tVar3 : arrayList) {
            tVar3.g(c0Var.a(tVar3.n()));
        }
        return c0Var;
    }

    public c0 h() {
        return this.f11625e.c();
    }

    public void i(jxl.write.biff.d0 d0Var) throws IOException {
        Iterator it = this.f11622b.iterator();
        while (it.hasNext()) {
            d0Var.e((z) it.next());
        }
        Iterator it2 = this.f11623c.iterator();
        while (it2.hasNext()) {
            d0Var.e((n0) it2.next());
        }
        d0Var.e(new f(16, 3));
        d0Var.e(new f(17, 6));
        d0Var.e(new f(18, 4));
        d0Var.e(new f(19, 7));
        d0Var.e(new f(0, 0));
        d0Var.e(new f(20, 5));
    }
}
