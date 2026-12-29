package b.d.a.a.i;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: TransportRuntime.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile s f2326e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.d.a.a.i.y.a f2327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.y.a f2328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.x.e f2329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.jobscheduling.m f2330d;

    r(b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, b.d.a.a.i.x.e eVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.m mVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.q qVar) {
        this.f2327a = aVar;
        this.f2328b = aVar2;
        this.f2329c = eVar;
        this.f2330d = mVar;
        qVar.a();
    }

    private h b(l lVar) {
        h.a aVarA = h.a();
        aVarA.i(this.f2327a.a());
        aVarA.k(this.f2328b.a());
        aVarA.j(lVar.g());
        aVarA.h(new g(lVar.b(), lVar.d()));
        aVarA.g(lVar.c().a());
        return aVarA.d();
    }

    public static r c() {
        s sVar = f2326e;
        if (sVar != null) {
            return sVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<b.d.a.a.b> d(e eVar) {
        return eVar instanceof f ? Collections.unmodifiableSet(((f) eVar).a()) : Collections.singleton(b.d.a.a.b.b("proto"));
    }

    public static void f(Context context) {
        if (f2326e == null) {
            synchronized (r.class) {
                if (f2326e == null) {
                    s.a aVarD = d.d();
                    aVarD.a(context);
                    f2326e = aVarD.b();
                }
            }
        }
    }

    @Override // b.d.a.a.i.q
    public void a(l lVar, b.d.a.a.h hVar) {
        this.f2329c.a(lVar.f().e(lVar.c().c()), b(lVar), hVar);
    }

    public com.google.android.datatransport.runtime.scheduling.jobscheduling.m e() {
        return this.f2330d;
    }

    public b.d.a.a.g g(e eVar) {
        Set<b.d.a.a.b> setD = d(eVar);
        m.a aVarA = m.a();
        aVarA.b(eVar.getName());
        aVarA.c(eVar.getExtras());
        return new n(setD, aVarA.a(), this);
    }

    @Deprecated
    public b.d.a.a.g h(String str) {
        Set<b.d.a.a.b> setD = d(null);
        m.a aVarA = m.a();
        aVarA.b(str);
        return new n(setD, aVarA.a(), this);
    }
}
