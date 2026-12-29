package jxl.biff.drawing;

/* JADX INFO: compiled from: EscherRecord.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f11739a;

    static {
        jxl.common.b.a(t.class);
    }

    protected t(u uVar) {
        this.f11739a = uVar;
    }

    byte[] a() {
        return this.f11739a.a();
    }

    abstract byte[] b();

    protected final w c() {
        return this.f11739a.b();
    }

    protected final int d() {
        return this.f11739a.c();
    }

    public int e() {
        return this.f11739a.d() + 8;
    }

    protected final int f() {
        return this.f11739a.e();
    }

    protected int g() {
        return this.f11739a.f();
    }

    public v h() {
        return this.f11739a.g();
    }

    protected void i(boolean z) {
        this.f11739a.i(z);
    }

    final byte[] j(byte[] bArr) {
        return this.f11739a.j(bArr);
    }

    protected final void k(int i) {
        this.f11739a.k(i);
    }

    protected final void l(int i) {
        this.f11739a.l(i);
    }

    protected t(v vVar) {
        this.f11739a = new u(vVar);
    }
}
