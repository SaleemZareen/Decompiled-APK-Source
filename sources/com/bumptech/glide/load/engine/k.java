package com.bumptech.glide.load.engine;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Engine.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements m, com.bumptech.glide.load.engine.a0.h.a, p.a {
    private static final boolean i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f3260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f3261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.a0.h f3262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f3263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f3264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f3265f;
    private final a g;
    private final com.bumptech.glide.load.engine.a h;

    /* JADX INFO: compiled from: Engine.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f3266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a.h.k.e<h<?>> f3267b = com.bumptech.glide.r.l.a.d(150, new C0122a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3268c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Engine.java */
        class C0122a implements com.bumptech.glide.r.l.a.d<h<?>> {
            C0122a() {
            }

            @Override // com.bumptech.glide.r.l.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f3266a, aVar.f3267b);
            }
        }

        a(h.e eVar) {
            this.f3266a = eVar;
        }

        <R> h<R> a(com.bumptech.glide.e eVar, Object obj, n nVar, com.bumptech.glide.load.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, com.bumptech.glide.load.k<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.h hVar, h.b<R> bVar) {
            h hVarB = this.f3267b.b();
            com.bumptech.glide.r.j.d(hVarB);
            h hVar2 = hVarB;
            int i3 = this.f3268c;
            this.f3268c = i3 + 1;
            hVar2.M(eVar, obj, nVar, fVar, i, i2, cls, cls2, gVar, jVar, map, z, z2, z3, hVar, bVar, i3);
            return hVar2;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final m f3274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final a.h.k.e<l<?>> f3275f = com.bumptech.glide.r.l.a.d(150, new a());

        /* JADX INFO: compiled from: Engine.java */
        class a implements com.bumptech.glide.r.l.a.d<l<?>> {
            a() {
            }

            @Override // com.bumptech.glide.r.l.a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l<?> a() {
                b bVar = b.this;
                return new l<>(bVar.f3270a, bVar.f3271b, bVar.f3272c, bVar.f3273d, bVar.f3274e, bVar.f3275f);
            }
        }

        b(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar) {
            this.f3270a = aVar;
            this.f3271b = aVar2;
            this.f3272c = aVar3;
            this.f3273d = aVar4;
            this.f3274e = mVar;
        }

        <R> l<R> a(com.bumptech.glide.load.f fVar, boolean z, boolean z2, boolean z3, boolean z4) {
            l lVarB = this.f3275f.b();
            com.bumptech.glide.r.j.d(lVarB);
            l lVar = lVarB;
            lVar.l(fVar, z, z2, z3, z4);
            return lVar;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.engine.a0.a.InterfaceC0117a f3277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.a0.a f3278b;

        c(com.bumptech.glide.load.engine.a0.a.InterfaceC0117a interfaceC0117a) {
            this.f3277a = interfaceC0117a;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public com.bumptech.glide.load.engine.a0.a a() {
            if (this.f3278b == null) {
                synchronized (this) {
                    if (this.f3278b == null) {
                        this.f3278b = this.f3277a.b();
                    }
                    if (this.f3278b == null) {
                        this.f3278b = new com.bumptech.glide.load.engine.a0.b();
                    }
                }
            }
            return this.f3278b;
        }
    }

    /* JADX INFO: compiled from: Engine.java */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l<?> f3279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.p.g f3280b;

        d(com.bumptech.glide.p.g gVar, l<?> lVar) {
            this.f3280b = gVar;
            this.f3279a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f3279a.r(this.f3280b);
            }
        }
    }

    public k(com.bumptech.glide.load.engine.a0.h hVar, com.bumptech.glide.load.engine.a0.a.InterfaceC0117a interfaceC0117a, com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, boolean z) {
        this(hVar, interfaceC0117a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private p<?> e(com.bumptech.glide.load.f fVar) {
        u<?> uVarE = this.f3262c.e(fVar);
        if (uVarE == null) {
            return null;
        }
        return uVarE instanceof p ? (p) uVarE : new p<>(uVarE, true, true);
    }

    private p<?> g(com.bumptech.glide.load.f fVar, boolean z) {
        if (!z) {
            return null;
        }
        p<?> pVarE = this.h.e(fVar);
        if (pVarE != null) {
            pVarE.a();
        }
        return pVarE;
    }

    private p<?> h(com.bumptech.glide.load.f fVar, boolean z) {
        if (!z) {
            return null;
        }
        p<?> pVarE = e(fVar);
        if (pVarE != null) {
            pVarE.a();
            this.h.a(fVar, pVarE);
        }
        return pVarE;
    }

    private static void i(String str, long j, com.bumptech.glide.load.f fVar) {
        Log.v("Engine", str + " in " + com.bumptech.glide.r.f.a(j) + "ms, key: " + fVar);
    }

    @Override // com.bumptech.glide.load.engine.a0.h.a
    public void a(u<?> uVar) {
        this.f3264e.a(uVar);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void b(l<?> lVar, com.bumptech.glide.load.f fVar, p<?> pVar) {
        if (pVar != null) {
            pVar.h(fVar, this);
            if (pVar.c()) {
                this.h.a(fVar, pVar);
            }
        }
        this.f3260a.d(fVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void c(l<?> lVar, com.bumptech.glide.load.f fVar) {
        this.f3260a.d(fVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.p.a
    public synchronized void d(com.bumptech.glide.load.f fVar, p<?> pVar) {
        this.h.d(fVar);
        if (pVar.c()) {
            this.f3262c.d(fVar, pVar);
        } else {
            this.f3264e.a(pVar);
        }
    }

    public synchronized <R> d f(com.bumptech.glide.e eVar, Object obj, com.bumptech.glide.load.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.g gVar, j jVar, Map<Class<?>, com.bumptech.glide.load.k<?>> map, boolean z, boolean z2, com.bumptech.glide.load.h hVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.p.g gVar2, Executor executor) {
        boolean z7 = i;
        long jB = z7 ? com.bumptech.glide.r.f.b() : 0L;
        n nVarA = this.f3261b.a(obj, fVar, i2, i3, map, cls, cls2, hVar);
        p<?> pVarG = g(nVarA, z3);
        if (pVarG != null) {
            gVar2.b(pVarG, com.bumptech.glide.load.a.MEMORY_CACHE);
            if (z7) {
                i("Loaded resource from active resources", jB, nVarA);
            }
            return null;
        }
        p<?> pVarH = h(nVarA, z3);
        if (pVarH != null) {
            gVar2.b(pVarH, com.bumptech.glide.load.a.MEMORY_CACHE);
            if (z7) {
                i("Loaded resource from cache", jB, nVarA);
            }
            return null;
        }
        l<?> lVarA = this.f3260a.a(nVarA, z6);
        if (lVarA != null) {
            lVarA.d(gVar2, executor);
            if (z7) {
                i("Added to existing load", jB, nVarA);
            }
            return new d(gVar2, lVarA);
        }
        l<R> lVarA2 = this.f3263d.a(nVarA, z3, z4, z5, z6);
        h<R> hVarA = this.g.a(eVar, obj, nVarA, fVar, i2, i3, cls, cls2, gVar, jVar, map, z, z2, z6, hVar, lVarA2);
        this.f3260a.c(nVarA, lVarA2);
        lVarA2.d(gVar2, executor);
        lVarA2.s(hVarA);
        if (z7) {
            i("Started new load", jB, nVarA);
        }
        return new d(gVar2, lVarA2);
    }

    public void j(u<?> uVar) {
        if (!(uVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) uVar).g();
    }

    k(com.bumptech.glide.load.engine.a0.h hVar, com.bumptech.glide.load.engine.a0.a.InterfaceC0117a interfaceC0117a, com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, r rVar, o oVar, com.bumptech.glide.load.engine.a aVar5, b bVar, a aVar6, x xVar, boolean z) {
        this.f3262c = hVar;
        c cVar = new c(interfaceC0117a);
        this.f3265f = cVar;
        com.bumptech.glide.load.engine.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.engine.a(z) : aVar5;
        this.h = aVar7;
        aVar7.f(this);
        this.f3261b = oVar == null ? new o() : oVar;
        this.f3260a = rVar == null ? new r() : rVar;
        this.f3263d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this) : bVar;
        this.g = aVar6 == null ? new a(cVar) : aVar6;
        this.f3264e = xVar == null ? new x() : xVar;
        hVar.c(this);
    }
}
