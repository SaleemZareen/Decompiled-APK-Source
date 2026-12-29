package com.google.firebase.database.s;

import com.google.firebase.database.DatabaseException;
import java.io.File;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Context.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.google.firebase.database.t.d f8767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected k f8768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.google.firebase.database.s.a f8769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected q f8770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f8771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected List<String> f8772f;
    protected String g;
    protected boolean i;
    protected com.google.firebase.c k;
    private com.google.firebase.database.s.g0.e l;
    private m o;
    protected com.google.firebase.database.t.d.a h = com.google.firebase.database.t.d.a.INFO;
    protected long j = 10485760;
    private boolean m = false;
    private boolean n = false;

    /* JADX INFO: compiled from: Context.java */
    class a implements com.google.firebase.database.s.a.InterfaceC0263a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScheduledExecutorService f8773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.r.c.a f8774b;

        a(ScheduledExecutorService scheduledExecutorService, com.google.firebase.database.r.c.a aVar) {
            this.f8773a = scheduledExecutorService;
            this.f8774b = aVar;
        }

        @Override // com.google.firebase.database.s.a.InterfaceC0263a
        public void a(String str) {
            this.f8773a.execute(f.a(this.f8774b, str));
        }

        @Override // com.google.firebase.database.s.a.InterfaceC0263a
        public void b(String str) {
            this.f8773a.execute(e.a(this.f8774b, str));
        }
    }

    private void D() {
        this.f8768b.a();
        this.f8770d.a();
    }

    private static com.google.firebase.database.r.c E(com.google.firebase.database.s.a aVar, ScheduledExecutorService scheduledExecutorService) {
        return d.b(aVar, scheduledExecutorService);
    }

    private String b(String str) {
        return "Firebase/5/" + com.google.firebase.database.f.f() + "/" + str;
    }

    private void c() {
        com.google.android.gms.common.internal.p.l(this.f8769c, "You must register an authTokenProvider before initializing Context.");
    }

    private void d() {
        if (this.f8768b == null) {
            this.f8768b = r().c(this);
        }
    }

    private void e() {
        if (this.f8767a == null) {
            this.f8767a = r().e(this, this.h, this.f8772f);
        }
    }

    private void f() {
        if (this.f8770d == null) {
            this.f8770d = this.o.g(this);
        }
    }

    private void g() {
        if (this.f8771e == null) {
            this.f8771e = "default";
        }
    }

    private void h() {
        if (this.g == null) {
            this.g = b(r().b(this));
        }
    }

    private ScheduledExecutorService m() {
        q qVarS = s();
        if (qVarS instanceof com.google.firebase.database.s.h0.c) {
            return ((com.google.firebase.database.s.h0.c) qVarS).c();
        }
        throw new RuntimeException("Custom run loops are not supported!");
    }

    private m r() {
        if (this.o == null) {
            x();
        }
        return this.o;
    }

    private void w() {
        e();
        r();
        h();
        d();
        f();
        g();
        c();
    }

    private synchronized void x() {
        this.o = new com.google.firebase.database.p.h(this.k);
    }

    public com.google.firebase.database.r.h B(com.google.firebase.database.r.f fVar, com.google.firebase.database.r.h.a aVar) {
        return r().f(this, k(), fVar, aVar);
    }

    public void C() {
        if (this.n) {
            D();
            this.n = false;
        }
    }

    protected void a() {
        if (y()) {
            throw new DatabaseException("Modifications to DatabaseConfig objects must occur before they are in use");
        }
    }

    synchronized void i() {
        if (!this.m) {
            this.m = true;
            w();
        }
    }

    public com.google.firebase.database.s.a j() {
        return this.f8769c;
    }

    public com.google.firebase.database.r.d k() {
        return new com.google.firebase.database.r.d(o(), E(j(), m()), m(), z(), com.google.firebase.database.f.f(), v(), this.k.m().c(), t().getAbsolutePath());
    }

    public k l() {
        return this.f8768b;
    }

    public com.google.firebase.database.t.c n(String str) {
        return new com.google.firebase.database.t.c(this.f8767a, str);
    }

    public com.google.firebase.database.t.d o() {
        return this.f8767a;
    }

    public long p() {
        return this.j;
    }

    com.google.firebase.database.s.g0.e q(String str) {
        com.google.firebase.database.s.g0.e eVar = this.l;
        if (eVar != null) {
            return eVar;
        }
        if (!this.i) {
            return new com.google.firebase.database.s.g0.d();
        }
        com.google.firebase.database.s.g0.e eVarA = this.o.a(this, str);
        if (eVarA != null) {
            return eVarA;
        }
        throw new IllegalArgumentException("You have enabled persistence, but persistence is not supported on this platform.");
    }

    public q s() {
        return this.f8770d;
    }

    public File t() {
        return r().d();
    }

    public String u() {
        return this.f8771e;
    }

    public String v() {
        return this.g;
    }

    public boolean y() {
        return this.m;
    }

    public boolean z() {
        return this.i;
    }
}
