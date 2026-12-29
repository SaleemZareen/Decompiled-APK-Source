package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f1724b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1723a = obj;
        this.f1724b = b.f1731c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.a aVar) {
        this.f1724b.a(kVar, aVar, this.f1723a);
    }
}
