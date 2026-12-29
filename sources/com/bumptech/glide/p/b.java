package com.bumptech.glide.p;

/* JADX INFO: compiled from: ErrorRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f3602f;
    private c g;
    private c h;

    public b(d dVar) {
        this.f3602f = dVar;
    }

    private boolean n(c cVar) {
        return cVar.equals(this.g) || (this.g.f() && cVar.equals(this.h));
    }

    private boolean o() {
        d dVar = this.f3602f;
        return dVar == null || dVar.m(this);
    }

    private boolean p() {
        d dVar = this.f3602f;
        return dVar == null || dVar.h(this);
    }

    private boolean q() {
        d dVar = this.f3602f;
        return dVar == null || dVar.i(this);
    }

    private boolean r() {
        d dVar = this.f3602f;
        return dVar != null && dVar.b();
    }

    @Override // com.bumptech.glide.p.d
    public void a(c cVar) {
        if (!cVar.equals(this.h)) {
            if (this.h.isRunning()) {
                return;
            }
            this.h.j();
        } else {
            d dVar = this.f3602f;
            if (dVar != null) {
                dVar.a(this);
            }
        }
    }

    @Override // com.bumptech.glide.p.d
    public boolean b() {
        return r() || l();
    }

    @Override // com.bumptech.glide.p.c
    public boolean c() {
        return (this.g.f() ? this.h : this.g).c();
    }

    @Override // com.bumptech.glide.p.c
    public void clear() {
        this.g.clear();
        if (this.h.isRunning()) {
            this.h.clear();
        }
    }

    @Override // com.bumptech.glide.p.c
    public void d() {
        this.g.d();
        this.h.d();
    }

    @Override // com.bumptech.glide.p.c
    public boolean e(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        return this.g.e(bVar.g) && this.h.e(bVar.h);
    }

    @Override // com.bumptech.glide.p.c
    public boolean f() {
        return this.g.f() && this.h.f();
    }

    @Override // com.bumptech.glide.p.c
    public boolean g() {
        return (this.g.f() ? this.h : this.g).g();
    }

    @Override // com.bumptech.glide.p.d
    public boolean h(c cVar) {
        return p() && n(cVar);
    }

    @Override // com.bumptech.glide.p.d
    public boolean i(c cVar) {
        return q() && n(cVar);
    }

    @Override // com.bumptech.glide.p.c
    public boolean isRunning() {
        return (this.g.f() ? this.h : this.g).isRunning();
    }

    @Override // com.bumptech.glide.p.c
    public void j() {
        if (this.g.isRunning()) {
            return;
        }
        this.g.j();
    }

    @Override // com.bumptech.glide.p.d
    public void k(c cVar) {
        d dVar = this.f3602f;
        if (dVar != null) {
            dVar.k(this);
        }
    }

    @Override // com.bumptech.glide.p.c
    public boolean l() {
        return (this.g.f() ? this.h : this.g).l();
    }

    @Override // com.bumptech.glide.p.d
    public boolean m(c cVar) {
        return o() && n(cVar);
    }

    public void s(c cVar, c cVar2) {
        this.g = cVar;
        this.h = cVar2;
    }
}
