package androidx.fragment.app;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
class w implements androidx.lifecycle.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.lifecycle.l f1701f = null;

    w() {
    }

    void a(androidx.lifecycle.g.a aVar) {
        this.f1701f.i(aVar);
    }

    void b() {
        if (this.f1701f == null) {
            this.f1701f = new androidx.lifecycle.l(this);
        }
    }

    boolean c() {
        return this.f1701f != null;
    }

    void d(androidx.lifecycle.g.b bVar) {
        this.f1701f.p(bVar);
    }

    @Override // androidx.lifecycle.k
    public androidx.lifecycle.g getLifecycle() {
        b();
        return this.f1701f;
    }
}
