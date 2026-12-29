package jxl.biff.formula;

/* JADX INFO: compiled from: FormulaParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s0 f11824a;

    static {
        jxl.common.b.a(v.class);
    }

    public v(byte[] bArr, jxl.a aVar, t tVar, jxl.biff.j0 j0Var, jxl.j jVar, q0 q0Var) throws FormulaException {
        if (tVar.d() != null) {
            tVar.d().y();
            throw null;
        }
        jxl.common.a.a(j0Var != null);
        this.f11824a = new h1(bArr, aVar, tVar, j0Var, jVar, q0Var);
    }

    public byte[] a() {
        return this.f11824a.b();
    }

    public String b() throws FormulaException {
        return this.f11824a.c();
    }

    public void c() throws FormulaException {
        this.f11824a.a();
    }

    public v(String str, t tVar, jxl.biff.j0 j0Var, jxl.j jVar, q0 q0Var) {
        this.f11824a = new z0(str, tVar, j0Var, jVar, q0Var);
    }
}
