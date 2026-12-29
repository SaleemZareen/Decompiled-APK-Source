package b.d.a.a.i.x;

import b.d.a.a.i.m;
import b.d.a.a.i.r;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.s;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: DefaultScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f2344f = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f2345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f2347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f2348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.synchronization.a f2349e;

    public c(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, s sVar, b.d.a.a.i.x.j.c cVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        this.f2346b = executor;
        this.f2347c = eVar;
        this.f2345a = sVar;
        this.f2348d = cVar;
        this.f2349e = aVar;
    }

    static /* synthetic */ Object b(c cVar, m mVar, b.d.a.a.i.h hVar) {
        cVar.f2348d.H0(mVar, hVar);
        cVar.f2345a.a(mVar, 1);
        return null;
    }

    static /* synthetic */ void c(c cVar, m mVar, b.d.a.a.h hVar, b.d.a.a.i.h hVar2) {
        try {
            com.google.android.datatransport.runtime.backends.m mVarB = cVar.f2347c.b(mVar.b());
            if (mVarB != null) {
                cVar.f2349e.a(b.a(cVar, mVar, mVarB.a(hVar2)));
                hVar.a(null);
            } else {
                String str = String.format("Transport backend '%s' is not registered", mVar.b());
                f2344f.warning(str);
                hVar.a(new IllegalArgumentException(str));
            }
        } catch (Exception e2) {
            f2344f.warning("Error scheduling event " + e2.getMessage());
            hVar.a(e2);
        }
    }

    @Override // b.d.a.a.i.x.e
    public void a(m mVar, b.d.a.a.i.h hVar, b.d.a.a.h hVar2) {
        this.f2346b.execute(a.a(this, mVar, hVar2, hVar));
    }
}
