package jxl.biff;

/* JADX INFO: compiled from: DataValiditySettingsRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class s extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f11904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j0 f11905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jxl.biff.formula.t f11906f;
    private jxl.j g;

    static {
        jxl.common.b.a(s.class);
    }

    public s(o oVar) {
        super(i0.H0);
        this.f11904d = oVar;
    }

    private void F() {
        if (this.f11904d == null) {
            this.f11904d = new o(this.f11903c, this.f11906f, this.f11905e, this.g);
        }
    }

    o A() {
        return this.f11904d;
    }

    public int B() {
        if (this.f11904d == null) {
            F();
        }
        return this.f11904d.d();
    }

    public int C() {
        if (this.f11904d == null) {
            F();
        }
        return this.f11904d.e();
    }

    public int D() {
        if (this.f11904d == null) {
            F();
        }
        return this.f11904d.f();
    }

    public int E() {
        if (this.f11904d == null) {
            F();
        }
        return this.f11904d.g();
    }

    void G(q qVar) {
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        o oVar = this.f11904d;
        return oVar == null ? this.f11903c : oVar.c();
    }
}
