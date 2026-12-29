package jxl.biff.formula;

/* JADX INFO: compiled from: ParseItem.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r0 f11814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11815b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11816c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0 f11817d = q0.f11812a;

    static {
        jxl.common.b.a(r0.class);
    }

    abstract byte[] a();

    protected final q0 b() {
        return this.f11817d;
    }

    abstract void c(StringBuffer stringBuffer);

    final boolean d() {
        return this.f11815b;
    }

    protected void e() {
        this.f11816c = true;
    }

    protected void f(r0 r0Var) {
        this.f11814a = r0Var;
    }

    protected void g(q0 q0Var) {
        this.f11817d = q0Var;
    }

    protected void h() {
        this.f11815b = true;
        r0 r0Var = this.f11814a;
        if (r0Var == null || r0Var.d()) {
            return;
        }
        this.f11814a.h();
    }

    protected final boolean i() {
        return this.f11816c;
    }
}
