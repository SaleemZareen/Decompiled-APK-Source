package b.d.a.a.i;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements b.d.a.a.i.u.a.b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.x.e> f2333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.m> f2334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.q> f2335e;

    public t(d.a.a<b.d.a.a.i.y.a> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<b.d.a.a.i.x.e> aVar3, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.m> aVar4, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.q> aVar5) {
        this.f2331a = aVar;
        this.f2332b = aVar2;
        this.f2333c = aVar3;
        this.f2334d = aVar4;
        this.f2335e = aVar5;
    }

    public static t a(d.a.a<b.d.a.a.i.y.a> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<b.d.a.a.i.x.e> aVar3, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.m> aVar4, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.q> aVar5) {
        return new t(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static r c(b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, b.d.a.a.i.x.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.m mVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.q qVar) {
        return new r(aVar, aVar2, eVar, mVar, qVar);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c(this.f2331a.get(), this.f2332b.get(), this.f2333c.get(), this.f2334d.get(), this.f2335e.get());
    }
}
