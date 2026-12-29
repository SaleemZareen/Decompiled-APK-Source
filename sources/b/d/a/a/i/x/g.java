package b.d.a.a.i.x;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b.d.a.a.i.u.a.b<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2355a;

    public g(d.a.a<b.d.a.a.i.y.a> aVar) {
        this.f2355a = aVar;
    }

    public static com.google.android.datatransport.runtime.scheduling.jobscheduling.g a(b.d.a.a.i.y.a aVar) {
        com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVarA = f.a(aVar);
        b.d.a.a.i.u.a.d.c(gVarA, "Cannot return null from a non-@Nullable @Provides method");
        return gVarA;
    }

    public static g b(d.a.a<b.d.a.a.i.y.a> aVar) {
        return new g(aVar);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.google.android.datatransport.runtime.scheduling.jobscheduling.g get() {
        return a(this.f2355a.get());
    }
}
