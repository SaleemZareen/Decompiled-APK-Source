package com.bumptech.glide.p;

/* JADX INFO: compiled from: ThumbnailRequestCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements d, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f3605f;
    private c g;
    private c h;
    private boolean i;

    i() {
        this(null);
    }

    private boolean n() {
        d dVar = this.f3605f;
        return dVar == null || dVar.m(this);
    }

    private boolean o() {
        d dVar = this.f3605f;
        return dVar == null || dVar.h(this);
    }

    private boolean p() {
        d dVar = this.f3605f;
        return dVar == null || dVar.i(this);
    }

    private boolean q() {
        d dVar = this.f3605f;
        return dVar != null && dVar.b();
    }

    @Override // com.bumptech.glide.p.d
    public void a(c cVar) {
        d dVar;
        if (cVar.equals(this.g) && (dVar = this.f3605f) != null) {
            dVar.a(this);
        }
    }

    @Override // com.bumptech.glide.p.d
    public boolean b() {
        return q() || l();
    }

    @Override // com.bumptech.glide.p.c
    public boolean c() {
        return this.g.c() || this.h.c();
    }

    @Override // com.bumptech.glide.p.c
    public void clear() {
        this.i = false;
        this.h.clear();
        this.g.clear();
    }

    @Override // com.bumptech.glide.p.c
    public void d() {
        this.g.d();
        this.h.d();
    }

    @Override // com.bumptech.glide.p.c
    public boolean e(c cVar) {
        if (!(cVar instanceof i)) {
            return false;
        }
        i iVar = (i) cVar;
        c cVar2 = this.g;
        if (cVar2 == null) {
            if (iVar.g != null) {
                return false;
            }
        } else if (!cVar2.e(iVar.g)) {
            return false;
        }
        c cVar3 = this.h;
        c cVar4 = iVar.h;
        if (cVar3 == null) {
            if (cVar4 != null) {
                return false;
            }
        } else if (!cVar3.e(cVar4)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.p.c
    public boolean f() {
        return this.g.f();
    }

    @Override // com.bumptech.glide.p.c
    public boolean g() {
        return this.g.g();
    }

    @Override // com.bumptech.glide.p.d
    public boolean h(c cVar) {
        return o() && cVar.equals(this.g) && !b();
    }

    @Override // com.bumptech.glide.p.d
    public boolean i(c cVar) {
        return p() && (cVar.equals(this.g) || !this.g.l());
    }

    @Override // com.bumptech.glide.p.c
    public boolean isRunning() {
        return this.g.isRunning();
    }

    @Override // com.bumptech.glide.p.c
    public void j() {
        this.i = true;
        if (!this.g.c() && !this.h.isRunning()) {
            this.h.j();
        }
        if (!this.i || this.g.isRunning()) {
            return;
        }
        this.g.j();
    }

    @Override // com.bumptech.glide.p.d
    public void k(c cVar) {
        if (cVar.equals(this.h)) {
            return;
        }
        d dVar = this.f3605f;
        if (dVar != null) {
            dVar.k(this);
        }
        if (this.h.c()) {
            return;
        }
        this.h.clear();
    }

    @Override // com.bumptech.glide.p.c
    public boolean l() {
        return this.g.l() || this.h.l();
    }

    @Override // com.bumptech.glide.p.d
    public boolean m(c cVar) {
        return n() && cVar.equals(this.g);
    }

    public void r(c cVar, c cVar2) {
        this.g = cVar;
        this.h = cVar2;
    }

    public i(d dVar) {
        this.f3605f = dVar;
    }
}
