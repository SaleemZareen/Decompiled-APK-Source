package b.d.a.a.i.x;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.s;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements b.d.a.a.i.u.a.b<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Context> f2356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.x.j.c> f2357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> f2358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f2359d;

    public i(d.a.a<Context> aVar, d.a.a<b.d.a.a.i.x.j.c> aVar2, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> aVar3, d.a.a<b.d.a.a.i.y.a> aVar4) {
        this.f2356a = aVar;
        this.f2357b = aVar2;
        this.f2358c = aVar3;
        this.f2359d = aVar4;
    }

    public static i a(d.a.a<Context> aVar, d.a.a<b.d.a.a.i.x.j.c> aVar2, d.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.g> aVar3, d.a.a<b.d.a.a.i.y.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static s c(Context context, b.d.a.a.i.x.j.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.g gVar, b.d.a.a.i.y.a aVar) {
        s sVarA = h.a(context, cVar, gVar, aVar);
        b.d.a.a.i.u.a.d.c(sVarA, "Cannot return null from a non-@Nullable @Provides method");
        return sVarA;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c(this.f2356a.get(), this.f2357b.get(), this.f2358c.get(), this.f2359d.get());
    }
}
