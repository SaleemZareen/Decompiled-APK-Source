package jxl.write.biff;

import jxl.biff.NumFormatRecordsException;
import jxl.biff.formula.FormulaException;

/* JADX INFO: compiled from: CellValue.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends jxl.biff.l0 implements jxl.write.g {
    private static jxl.common.b k = jxl.common.b.a(j.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.biff.n0 f12072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jxl.biff.a0 f12073f;
    private boolean g;
    private s2 h;
    private jxl.write.h i;
    private boolean j;

    protected j(jxl.biff.i0 i0Var, int i, int i2) {
        this(i0Var, i, i2, jxl.write.m.f12205c);
        this.j = false;
    }

    private void B() {
        d2 d2VarR = this.h.o().r();
        jxl.biff.n0 n0VarC = d2VarR.c(this.f12072e);
        this.f12072e = n0VarC;
        try {
            if (n0VarC.a()) {
                return;
            }
            this.f12073f.b(this.f12072e);
        } catch (NumFormatRecordsException unused) {
            k.e("Maximum number of format records exceeded.  Using default format.");
            this.f12072e = d2VarR.g();
        }
    }

    public final void A() {
        jxl.write.h hVar = this.i;
        if (hVar == null) {
            return;
        }
        if (this.j) {
            this.j = false;
            return;
        }
        if (hVar.b() != null) {
            jxl.biff.drawing.i iVar = new jxl.biff.drawing.i(this.i.b(), this.f12071d, this.f12070c);
            iVar.n(this.i.d());
            iVar.m(this.i.c());
            this.h.f(iVar);
            this.h.o().i(iVar);
            this.i.k(iVar);
        }
        if (this.i.f()) {
            try {
                this.i.e().h(this.f12071d, this.f12070c, this.h.o(), this.h.o(), this.h.p());
            } catch (FormulaException unused) {
                jxl.common.a.a(false);
            }
            this.h.g(this);
            if (this.i.g()) {
                if (this.h.m() == null) {
                    jxl.biff.drawing.h hVar2 = new jxl.biff.drawing.h();
                    this.h.f(hVar2);
                    this.h.o().i(hVar2);
                    this.h.v(hVar2);
                }
                this.i.j(this.h.m());
            }
        }
    }

    final int C() {
        return this.f12072e.H();
    }

    final boolean D() {
        return this.g;
    }

    public final void E(jxl.biff.drawing.i iVar) {
        this.h.u(iVar);
    }

    public final void F() {
        this.h.t(this);
    }

    void G(jxl.biff.a0 a0Var, z1 z1Var, s2 s2Var) {
        this.g = true;
        this.h = s2Var;
        this.f12073f = a0Var;
        B();
        A();
    }

    @Override // jxl.a
    public jxl.b f() {
        return this.i;
    }

    @Override // jxl.write.g
    public void m(jxl.write.h hVar) {
        if (this.i != null) {
            k.e("current cell features for " + jxl.c.b(this) + " not null - overwriting");
            if (this.i.f() && this.i.e() != null && this.i.e().b()) {
                jxl.biff.o oVarE = this.i.e();
                k.e("Cannot add cell features to " + jxl.c.b(this) + " because it is part of the shared cell validation group " + jxl.c.a(oVarE.d(), oVarE.e()) + "-" + jxl.c.a(oVarE.f(), oVarE.g()));
                return;
            }
        }
        this.i = hVar;
        hVar.l(this);
        if (this.g) {
            A();
        }
    }

    @Override // jxl.a
    public jxl.k.d p() {
        return this.f12072e;
    }

    @Override // jxl.a
    public int s() {
        return this.f12070c;
    }

    @Override // jxl.write.g
    public void t(jxl.k.d dVar) {
        this.f12072e = (jxl.biff.n0) dVar;
        if (this.g) {
            jxl.common.a.a(this.f12073f != null);
            B();
        }
    }

    @Override // jxl.a
    public int u() {
        return this.f12071d;
    }

    @Override // jxl.write.g
    public jxl.write.h v() {
        return this.i;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[6];
        jxl.biff.d0.f(this.f12070c, bArr, 0);
        jxl.biff.d0.f(this.f12071d, bArr, 2);
        jxl.biff.d0.f(this.f12072e.H(), bArr, 4);
        return bArr;
    }

    protected j(jxl.biff.i0 i0Var, int i, int i2, jxl.k.d dVar) {
        super(i0Var);
        this.f12070c = i2;
        this.f12071d = i;
        this.f12072e = (jxl.biff.n0) dVar;
        this.g = false;
        this.j = false;
    }
}
