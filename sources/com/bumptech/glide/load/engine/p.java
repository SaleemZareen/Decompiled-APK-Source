package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: EngineResource.java */
/* JADX INFO: loaded from: classes.dex */
class p<Z> implements u<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3293f;
    private final boolean g;
    private final u<Z> h;
    private a i;
    private com.bumptech.glide.load.f j;
    private int k;
    private boolean l;

    /* JADX INFO: compiled from: EngineResource.java */
    interface a {
        void d(com.bumptech.glide.load.f fVar, p<?> pVar);
    }

    p(u<Z> uVar, boolean z, boolean z2) {
        com.bumptech.glide.r.j.d(uVar);
        this.h = uVar;
        this.f3293f = z;
        this.g = z2;
    }

    synchronized void a() {
        if (this.l) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.k++;
    }

    u<Z> b() {
        return this.h;
    }

    boolean c() {
        return this.f3293f;
    }

    @Override // com.bumptech.glide.load.engine.u
    public synchronized void d() {
        if (this.k > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.l) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.l = true;
        if (this.g) {
            this.h.d();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return this.h.e();
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<Z> f() {
        return this.h.f();
    }

    void g() {
        synchronized (this.i) {
            synchronized (this) {
                int i = this.k;
                if (i <= 0) {
                    throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
                }
                int i2 = i - 1;
                this.k = i2;
                if (i2 == 0) {
                    this.i.d(this.j, this);
                }
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    public Z get() {
        return this.h.get();
    }

    synchronized void h(com.bumptech.glide.load.f fVar, a aVar) {
        this.j = fVar;
        this.i = aVar;
    }

    public synchronized String toString() {
        return "EngineResource{isCacheable=" + this.f3293f + ", listener=" + this.i + ", key=" + this.j + ", acquired=" + this.k + ", isRecycled=" + this.l + ", resource=" + this.h + '}';
    }
}
