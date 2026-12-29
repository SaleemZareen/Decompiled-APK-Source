package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EngineJob.java */
/* JADX INFO: loaded from: classes.dex */
class l<R> implements h.b<R>, com.bumptech.glide.r.l.a.f {
    private static final c C = new c();
    private h<R> A;
    private volatile boolean B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final e f3282f;
    private final com.bumptech.glide.r.l.c g;
    private final a.h.k.e<l<?>> h;
    private final c i;
    private final m j;
    private final com.bumptech.glide.load.engine.b0.a k;
    private final com.bumptech.glide.load.engine.b0.a l;
    private final com.bumptech.glide.load.engine.b0.a m;
    private final com.bumptech.glide.load.engine.b0.a n;
    private final AtomicInteger o;
    private com.bumptech.glide.load.f p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private u<?> u;
    com.bumptech.glide.load.a v;
    private boolean w;
    GlideException x;
    private boolean y;
    p<?> z;

    /* JADX INFO: compiled from: EngineJob.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.bumptech.glide.p.g f3283f;

        a(com.bumptech.glide.p.g gVar) {
            this.f3283f = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (l.this) {
                if (l.this.f3282f.c(this.f3283f)) {
                    l.this.e(this.f3283f);
                }
                l.this.h();
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    private class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.bumptech.glide.p.g f3284f;

        b(com.bumptech.glide.p.g gVar) {
            this.f3284f = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (l.this) {
                if (l.this.f3282f.c(this.f3284f)) {
                    l.this.z.a();
                    l.this.f(this.f3284f);
                    l.this.r(this.f3284f);
                }
                l.this.h();
            }
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static class c {
        c() {
        }

        public <R> p<R> a(u<R> uVar, boolean z) {
            return new p<>(uVar, z, true);
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.p.g f3285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f3286b;

        d(com.bumptech.glide.p.g gVar, Executor executor) {
            this.f3285a = gVar;
            this.f3286b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f3285a.equals(((d) obj).f3285a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3285a.hashCode();
        }
    }

    /* JADX INFO: compiled from: EngineJob.java */
    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<d> f3287f;

        e() {
            this(new ArrayList(2));
        }

        private static d e(com.bumptech.glide.p.g gVar) {
            return new d(gVar, com.bumptech.glide.r.e.a());
        }

        void b(com.bumptech.glide.p.g gVar, Executor executor) {
            this.f3287f.add(new d(gVar, executor));
        }

        boolean c(com.bumptech.glide.p.g gVar) {
            return this.f3287f.contains(e(gVar));
        }

        void clear() {
            this.f3287f.clear();
        }

        e d() {
            return new e(new ArrayList(this.f3287f));
        }

        void f(com.bumptech.glide.p.g gVar) {
            this.f3287f.remove(e(gVar));
        }

        boolean isEmpty() {
            return this.f3287f.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f3287f.iterator();
        }

        int size() {
            return this.f3287f.size();
        }

        e(List<d> list) {
            this.f3287f = list;
        }
    }

    l(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar, a.h.k.e<l<?>> eVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, eVar, C);
    }

    private com.bumptech.glide.load.engine.b0.a j() {
        if (this.r) {
            return this.m;
        }
        return this.s ? this.n : this.l;
    }

    private boolean m() {
        return this.y || this.w || this.B;
    }

    private synchronized void q() {
        if (this.p == null) {
            throw new IllegalArgumentException();
        }
        this.f3282f.clear();
        this.p = null;
        this.z = null;
        this.u = null;
        this.y = false;
        this.B = false;
        this.w = false;
        this.A.V(false);
        this.A = null;
        this.x = null;
        this.v = null;
        this.h.a(this);
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void a(GlideException glideException) {
        synchronized (this) {
            this.x = glideException;
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.h.b
    public void b(u<R> uVar, com.bumptech.glide.load.a aVar) {
        synchronized (this) {
            this.u = uVar;
            this.v = aVar;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.h.b
    public void c(h<?> hVar) {
        j().execute(hVar);
    }

    synchronized void d(com.bumptech.glide.p.g gVar, Executor executor) {
        this.g.c();
        this.f3282f.b(gVar, executor);
        boolean z = true;
        if (this.w) {
            k(1);
            executor.execute(new b(gVar));
        } else if (this.y) {
            k(1);
            executor.execute(new a(gVar));
        } else {
            if (this.B) {
                z = false;
            }
            com.bumptech.glide.r.j.a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    synchronized void e(com.bumptech.glide.p.g gVar) {
        try {
            gVar.a(this.x);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    synchronized void f(com.bumptech.glide.p.g gVar) {
        try {
            gVar.b(this.z, this.v);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.b(th);
        }
    }

    void g() {
        if (m()) {
            return;
        }
        this.B = true;
        this.A.k();
        this.j.c(this, this.p);
    }

    synchronized void h() {
        this.g.c();
        com.bumptech.glide.r.j.a(m(), "Not yet complete!");
        int iDecrementAndGet = this.o.decrementAndGet();
        com.bumptech.glide.r.j.a(iDecrementAndGet >= 0, "Can't decrement below 0");
        if (iDecrementAndGet == 0) {
            p<?> pVar = this.z;
            if (pVar != null) {
                pVar.g();
            }
            q();
        }
    }

    @Override // com.bumptech.glide.r.l.a.f
    public com.bumptech.glide.r.l.c i() {
        return this.g;
    }

    synchronized void k(int i) {
        p<?> pVar;
        com.bumptech.glide.r.j.a(m(), "Not yet complete!");
        if (this.o.getAndAdd(i) == 0 && (pVar = this.z) != null) {
            pVar.a();
        }
    }

    synchronized l<R> l(com.bumptech.glide.load.f fVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.p = fVar;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = z4;
        return this;
    }

    void n() {
        synchronized (this) {
            this.g.c();
            if (this.B) {
                q();
                return;
            }
            if (this.f3282f.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.y) {
                throw new IllegalStateException("Already failed once");
            }
            this.y = true;
            com.bumptech.glide.load.f fVar = this.p;
            e eVarD = this.f3282f.d();
            k(eVarD.size() + 1);
            this.j.b(this, fVar, null);
            for (d dVar : eVarD) {
                dVar.f3286b.execute(new a(dVar.f3285a));
            }
            h();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            this.g.c();
            if (this.B) {
                this.u.d();
                q();
                return;
            }
            if (this.f3282f.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.w) {
                throw new IllegalStateException("Already have resource");
            }
            this.z = this.i.a(this.u, this.q);
            this.w = true;
            e eVarD = this.f3282f.d();
            k(eVarD.size() + 1);
            this.j.b(this, this.p, this.z);
            for (d dVar : eVarD) {
                dVar.f3286b.execute(new b(dVar.f3285a));
            }
            h();
        }
    }

    boolean p() {
        return this.t;
    }

    synchronized void r(com.bumptech.glide.p.g gVar) {
        this.g.c();
        this.f3282f.f(gVar);
        if (this.f3282f.isEmpty()) {
            g();
            if ((this.w || this.y) && this.o.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(h<R> hVar) {
        this.A = hVar;
        (hVar.b0() ? this.k : j()).execute(hVar);
    }

    l(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar, a.h.k.e<l<?>> eVar, c cVar) {
        this.f3282f = new e();
        this.g = com.bumptech.glide.r.l.c.a();
        this.o = new AtomicInteger();
        this.k = aVar;
        this.l = aVar2;
        this.m = aVar3;
        this.n = aVar4;
        this.j = mVar;
        this.h = eVar;
        this.i = cVar;
    }
}
