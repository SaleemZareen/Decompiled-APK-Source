package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: LockedResource.java */
/* JADX INFO: loaded from: classes.dex */
final class t<Z> implements u<Z>, com.bumptech.glide.r.l.a.f {
    private static final a.h.k.e<t<?>> j = com.bumptech.glide.r.l.a.d(20, new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.r.l.c f3299f = com.bumptech.glide.r.l.c.a();
    private u<Z> g;
    private boolean h;
    private boolean i;

    /* JADX INFO: compiled from: LockedResource.java */
    class a implements com.bumptech.glide.r.l.a.d<t<?>> {
        a() {
        }

        @Override // com.bumptech.glide.r.l.a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t<?> a() {
            return new t<>();
        }
    }

    t() {
    }

    private void a(u<Z> uVar) {
        this.i = false;
        this.h = true;
        this.g = uVar;
    }

    static <Z> t<Z> b(u<Z> uVar) {
        t tVarB = j.b();
        com.bumptech.glide.r.j.d(tVarB);
        t tVar = tVarB;
        tVar.a(uVar);
        return tVar;
    }

    private void c() {
        this.g = null;
        j.a(this);
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void d() {
        this.f3299f.c();
        this.i = true;
        if (!this.h) {
            this.g.d();
            c();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return this.g.e();
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<Z> f() {
        return this.g.f();
    }

    synchronized void g() {
        this.f3299f.c();
        if (!this.h) {
            throw new IllegalStateException("Already unlocked");
        }
        this.h = false;
        if (this.i) {
            d();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    public Z get() {
        return this.g.get();
    }

    @Override // com.bumptech.glide.r.l.a.f
    public com.bumptech.glide.r.l.c i() {
        return this.f3299f;
    }
}
