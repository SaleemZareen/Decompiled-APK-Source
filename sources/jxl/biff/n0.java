package jxl.biff;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: XFRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class n0 extends l0 implements jxl.k.d {
    private static jxl.common.b K = jxl.common.b.a(n0.class);
    public static final b L;
    protected static final c M;
    protected static final c N;
    private int A;
    private int B;
    private x C;
    private t D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private a0 I;
    private b J;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f11876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private NumberFormat f11877f;
    private byte g;
    private int h;
    private boolean i;
    private boolean j;
    private jxl.k.a k;
    private jxl.k.n l;
    private jxl.k.g m;
    private boolean n;
    private int o;
    private boolean p;
    private jxl.k.c q;
    private jxl.k.c r;
    private jxl.k.c s;
    private jxl.k.c t;
    private jxl.k.e u;
    private jxl.k.e v;
    private jxl.k.e w;
    private jxl.k.e x;
    private jxl.k.e y;
    private jxl.k.k z;

    /* JADX INFO: compiled from: XFRecord.java */
    private static class b {
        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: XFRecord.java */
    protected static class c {
        private c() {
        }
    }

    static {
        SimpleDateFormat.getDateInstance(3);
        SimpleDateFormat.getDateInstance(2);
        new SimpleDateFormat("d-MMM");
        new SimpleDateFormat("MMM-yy");
        new SimpleDateFormat("h:mm a");
        new SimpleDateFormat("h:mm:ss a");
        new SimpleDateFormat("H:mm");
        new SimpleDateFormat("H:mm:ss");
        new SimpleDateFormat("M/d/yy H:mm");
        new SimpleDateFormat("mm:ss");
        new SimpleDateFormat("H:mm:ss");
        new SimpleDateFormat("mm:ss.S");
        new DecimalFormat("0");
        new DecimalFormat("0.00");
        new DecimalFormat("#,##0");
        new DecimalFormat("#,##0.00");
        new DecimalFormat("$#,##0;($#,##0)");
        new DecimalFormat("$#,##0;($#,##0)");
        new DecimalFormat("$#,##0.00;($#,##0.00)");
        new DecimalFormat("$#,##0.00;($#,##0.00)");
        new DecimalFormat("0%");
        new DecimalFormat("0.00%");
        new DecimalFormat("0.00E00");
        new DecimalFormat("#,##0;(#,##0)");
        new DecimalFormat("#,##0;(#,##0)");
        new DecimalFormat("#,##0.00;(#,##0.00)");
        new DecimalFormat("#,##0.00;(#,##0.00)");
        new DecimalFormat("#,##0;(#,##0)");
        new DecimalFormat("$#,##0;($#,##0)");
        new DecimalFormat("#,##0.00;(#,##0.00)");
        new DecimalFormat("$#,##0.00;($#,##0.00)");
        new DecimalFormat("##0.0E0");
        L = new b();
        M = new c();
        N = new c();
    }

    public n0(x xVar, t tVar) {
        super(i0.x);
        this.E = false;
        this.i = true;
        this.j = false;
        this.k = jxl.k.a.f11945c;
        this.l = jxl.k.n.f11982c;
        this.m = jxl.k.g.f11964c;
        this.n = false;
        jxl.k.c cVar = jxl.k.c.f11954d;
        this.q = cVar;
        this.r = cVar;
        this.s = cVar;
        this.t = cVar;
        jxl.k.e eVar = jxl.k.e.l;
        this.u = eVar;
        this.v = eVar;
        this.w = eVar;
        this.x = eVar;
        this.z = jxl.k.k.f11972c;
        this.y = jxl.k.e.f11961f;
        this.o = 0;
        this.p = false;
        this.g = (byte) 124;
        this.f11875d = 0;
        this.f11876e = null;
        this.C = xVar;
        this.D = tVar;
        this.J = L;
        this.F = false;
        this.H = false;
        this.G = true;
        jxl.common.a.a(xVar != null);
        jxl.common.a.a(this.D != null);
    }

    private void K() {
        int i = this.f11874c;
        d[] dVarArr = d.f11647b;
        if (i >= dVarArr.length || dVarArr[i] == null) {
            this.I.d(i);
        } else {
            d dVar = dVarArr[i];
        }
        this.C = this.I.c().b(this.h);
        x().a();
        throw null;
    }

    public jxl.k.e A(jxl.k.b bVar) {
        if (bVar == jxl.k.b.f11947a || bVar == jxl.k.b.f11948b) {
            return jxl.k.e.g;
        }
        if (!this.G) {
            K();
            throw null;
        }
        if (bVar == jxl.k.b.f11951e) {
            return this.u;
        }
        if (bVar == jxl.k.b.f11952f) {
            return this.v;
        }
        if (bVar == jxl.k.b.f11949c) {
            return this.w;
        }
        return bVar == jxl.k.b.f11950d ? this.x : jxl.k.e.f11959d;
    }

    public jxl.k.c B(jxl.k.b bVar) {
        if (bVar == jxl.k.b.f11947a || bVar == jxl.k.b.f11948b) {
            return jxl.k.c.f11954d;
        }
        if (!this.G) {
            K();
            throw null;
        }
        if (bVar == jxl.k.b.f11951e) {
            return this.q;
        }
        if (bVar == jxl.k.b.f11952f) {
            return this.r;
        }
        if (bVar == jxl.k.b.f11949c) {
            return this.s;
        }
        return bVar == jxl.k.b.f11950d ? this.t : jxl.k.c.f11954d;
    }

    public int C() {
        return this.h;
    }

    public int D() {
        return this.f11874c;
    }

    protected final boolean E() {
        return this.j;
    }

    protected final boolean F() {
        return this.i;
    }

    public NumberFormat G() {
        return this.f11877f;
    }

    public final int H() {
        return this.B;
    }

    public final boolean I() {
        if (!this.G) {
            K();
            throw null;
        }
        jxl.k.c cVar = this.q;
        jxl.k.c cVar2 = jxl.k.c.f11954d;
        return (cVar == cVar2 && this.r == cVar2 && this.s == cVar2 && this.t == cVar2) ? false : true;
    }

    public final void J(int i, a0 a0Var, y yVar) throws NumFormatRecordsException {
        this.B = i;
        this.I = a0Var;
        if (this.F || this.H) {
            this.E = true;
            return;
        }
        if (!this.C.a()) {
            yVar.a(this.C);
        }
        if (!this.D.a()) {
            a0Var.a(this.D);
        }
        this.h = this.C.A();
        this.f11874c = this.D.n();
        this.E = true;
    }

    public final boolean L() {
        return this.F;
    }

    void M(c0 c0Var) {
        this.B = c0Var.a(this.B);
        if (this.f11876e == M) {
            this.f11875d = c0Var.a(this.f11875d);
        }
    }

    public void N(x xVar) {
        this.C = xVar;
    }

    void O(int i) {
        this.h = i;
    }

    void P(int i) {
        this.f11874c = i;
    }

    protected void Q(jxl.k.b bVar, jxl.k.c cVar, jxl.k.e eVar) {
        jxl.common.a.a(!this.E);
        if (eVar == jxl.k.e.f11959d || eVar == jxl.k.e.f11958c) {
            eVar = jxl.k.e.g;
        }
        if (bVar == jxl.k.b.f11951e) {
            this.q = cVar;
            this.u = eVar;
        } else if (bVar == jxl.k.b.f11952f) {
            this.r = cVar;
            this.v = eVar;
        } else if (bVar == jxl.k.b.f11949c) {
            this.s = cVar;
            this.w = eVar;
        } else if (bVar == jxl.k.b.f11950d) {
            this.t = cVar;
            this.x = eVar;
        }
        this.g = (byte) (this.g | 32);
    }

    protected final void R(int i) {
        this.A = i | this.A;
    }

    protected void S(c cVar, int i) {
        this.f11876e = cVar;
        this.f11875d = i;
    }

    protected final void T(boolean z) {
        this.i = z;
        this.g = (byte) (this.g | 128);
    }

    public final void U() {
        if (this.E) {
            K.e("A default format has been initialized");
        }
        this.E = false;
    }

    public final boolean a() {
        return this.E;
    }

    @Override // jxl.k.d
    public jxl.k.f e() {
        if (this.G) {
            return this.C;
        }
        K();
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (!this.G) {
            K();
            throw null;
        }
        if (!n0Var.G) {
            n0Var.K();
            throw null;
        }
        if (this.f11876e == n0Var.f11876e && this.f11875d == n0Var.f11875d && this.i == n0Var.i && this.j == n0Var.j && this.g == n0Var.g && this.k == n0Var.k && this.l == n0Var.l && this.m == n0Var.m && this.n == n0Var.n && this.p == n0Var.p && this.o == n0Var.o && this.q == n0Var.q && this.r == n0Var.r && this.s == n0Var.s && this.t == n0Var.t && this.u == n0Var.u && this.v == n0Var.v && this.w == n0Var.w && this.x == n0Var.x && this.y == n0Var.y && this.z == n0Var.z) {
            if (this.E && n0Var.E) {
                if (this.h != n0Var.h || this.f11874c != n0Var.f11874c) {
                    return false;
                }
            } else if (!this.C.equals(n0Var.C) || !this.D.equals(n0Var.D)) {
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (!this.G) {
            K();
            throw null;
        }
        int i = ((((((629 + (this.j ? 1 : 0)) * 37) + (this.i ? 1 : 0)) * 37) + (this.n ? 1 : 0)) * 37) + (this.p ? 1 : 0);
        c cVar = this.f11876e;
        if (cVar == M) {
            i = (i * 37) + 1;
        } else if (cVar == N) {
            i = (i * 37) + 2;
        }
        return (37 * ((((((((((((((((((((((((((((((i * 37) + (this.k.a() + 1)) * 37) + (this.l.a() + 1)) * 37) + this.m.a()) ^ this.q.a().hashCode()) ^ this.r.a().hashCode()) ^ this.s.a().hashCode()) ^ this.t.a().hashCode()) * 37) + this.u.b()) * 37) + this.v.b()) * 37) + this.w.b()) * 37) + this.x.b()) * 37) + this.y.b()) * 37) + this.z.a() + 1) * 37) + this.g) * 37) + this.f11875d) * 37) + this.h) * 37) + this.f11874c)) + this.o;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        if (!this.G) {
            K();
            throw null;
        }
        byte[] bArr = new byte[20];
        d0.f(this.h, bArr, 0);
        d0.f(this.f11874c, bArr, 2);
        int i = F() ? 1 : 0;
        if (E()) {
            i |= 2;
        }
        if (this.f11876e == N) {
            i |= 4;
            this.f11875d = 65535;
        }
        d0.f((this.f11875d << 4) | i, bArr, 4);
        int iA = this.k.a();
        if (this.n) {
            iA |= 8;
        }
        d0.f(iA | (this.l.a() << 4) | (this.m.a() << 8), bArr, 6);
        bArr[9] = 16;
        int iB = (this.r.b() << 4) | this.q.b() | (this.s.b() << 8) | (this.t.b() << 12);
        d0.f(iB, bArr, 10);
        if (iB != 0) {
            int iB2 = (((byte) this.u.b()) & 127) | ((((byte) this.v.b()) & 127) << 7);
            int iB3 = (((byte) this.w.b()) & 127) | ((((byte) this.x.b()) & 127) << 7);
            d0.f(iB2, bArr, 12);
            d0.f(iB3, bArr, 14);
        }
        d0.f(this.z.a() << 10, bArr, 16);
        d0.f(this.y.b() | 8192, bArr, 18);
        int i2 = this.A | (this.o & 15);
        this.A = i2;
        if (this.p) {
            this.A = 16 | i2;
        } else {
            this.A = i2 & 239;
        }
        bArr[8] = (byte) this.A;
        if (this.J == L) {
            bArr[9] = this.g;
        }
        return bArr;
    }

    protected n0(n0 n0Var) {
        super(i0.x);
        this.E = false;
        this.i = n0Var.i;
        this.j = n0Var.j;
        this.k = n0Var.k;
        this.l = n0Var.l;
        this.m = n0Var.m;
        this.n = n0Var.n;
        this.q = n0Var.q;
        this.r = n0Var.r;
        this.s = n0Var.s;
        this.t = n0Var.t;
        this.u = n0Var.u;
        this.v = n0Var.v;
        this.w = n0Var.w;
        this.x = n0Var.x;
        this.z = n0Var.z;
        this.f11876e = n0Var.f11876e;
        this.o = n0Var.o;
        this.p = n0Var.p;
        this.f11875d = n0Var.f11875d;
        this.y = n0Var.y;
        this.C = n0Var.C;
        this.D = n0Var.D;
        this.h = n0Var.h;
        this.f11874c = n0Var.f11874c;
        this.G = n0Var.G;
        this.J = L;
        this.F = false;
        this.H = true;
    }
}
