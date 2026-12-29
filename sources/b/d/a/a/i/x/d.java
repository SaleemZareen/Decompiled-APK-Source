package b.d.a.a.i.x;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.s;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultScheduler_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b.d.a.a.i.u.a.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Executor> f2350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.backends.e> f2351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<s> f2352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.x.j.c> f2353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.synchronization.a> f2354e;

    public d(d.a.a<Executor> aVar, d.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, d.a.a<s> aVar3, d.a.a<b.d.a.a.i.x.j.c> aVar4, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar5) {
        this.f2350a = aVar;
        this.f2351b = aVar2;
        this.f2352c = aVar3;
        this.f2353d = aVar4;
        this.f2354e = aVar5;
    }

    public static d a(d.a.a<Executor> aVar, d.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, d.a.a<s> aVar3, d.a.a<b.d.a.a.i.x.j.c> aVar4, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, s sVar, b.d.a.a.i.x.j.c cVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        return new c(executor, eVar, sVar, cVar, aVar);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.f2350a.get(), this.f2351b.get(), this.f2352c.get(), this.f2353d.get(), this.f2354e.get());
    }
}
