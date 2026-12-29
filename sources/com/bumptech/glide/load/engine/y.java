package com.bumptech.glide.load.engine;

import android.util.Log;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SourceGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class y implements f, com.bumptech.glide.load.l.d.a<Object>, f.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g<?> f3308f;
    private final f.a g;
    private int h;
    private c i;
    private Object j;
    private volatile com.bumptech.glide.load.m.n.a<?> k;
    private d l;

    y(g<?> gVar, f.a aVar) {
        this.f3308f = gVar;
        this.g = aVar;
    }

    private void e(Object obj) {
        long jB = com.bumptech.glide.r.f.b();
        try {
            com.bumptech.glide.load.d<X> dVarP = this.f3308f.p(obj);
            e eVar = new e(dVarP, obj, this.f3308f.k());
            this.l = new d(this.k.f3409a, this.f3308f.o());
            this.f3308f.d().a(this.l, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.l + ", data: " + obj + ", encoder: " + dVarP + ", duration: " + com.bumptech.glide.r.f.a(jB));
            }
            this.k.f3411c.b();
            this.i = new c(Collections.singletonList(this.k.f3409a), this.f3308f, this);
        } catch (Throwable th) {
            this.k.f3411c.b();
            throw th;
        }
    }

    private boolean f() {
        return this.h < this.f3308f.g().size();
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        Object obj = this.j;
        if (obj != null) {
            this.j = null;
            e(obj);
        }
        c cVar = this.i;
        if (cVar != null && cVar.b()) {
            return true;
        }
        this.i = null;
        this.k = null;
        boolean z = false;
        while (!z && f()) {
            List<com.bumptech.glide.load.m.n.a<?>> listG = this.f3308f.g();
            int i = this.h;
            this.h = i + 1;
            this.k = listG.get(i);
            if (this.k != null && (this.f3308f.e().c(this.k.f3411c.e()) || this.f3308f.t(this.k.f3411c.a()))) {
                this.k.f3411c.f(this.f3308f.l(), this);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.l.d.a
    public void c(Exception exc) {
        this.g.g(this.l, exc, this.k.f3411c, this.k.f3411c.e());
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        com.bumptech.glide.load.m.n.a<?> aVar = this.k;
        if (aVar != null) {
            aVar.f3411c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.l.d.a
    public void d(Object obj) {
        j jVarE = this.f3308f.e();
        if (obj == null || !jVarE.c(this.k.f3411c.e())) {
            this.g.h(this.k.f3409a, obj, this.k.f3411c, this.k.f3411c.e(), this.l);
        } else {
            this.j = obj;
            this.g.a();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void g(com.bumptech.glide.load.f fVar, Exception exc, com.bumptech.glide.load.l.d<?> dVar, com.bumptech.glide.load.a aVar) {
        this.g.g(fVar, exc, dVar, this.k.f3411c.e());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void h(com.bumptech.glide.load.f fVar, Object obj, com.bumptech.glide.load.l.d<?> dVar, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.f fVar2) {
        this.g.h(fVar, obj, dVar, this.k.f3411c.e(), fVar);
    }
}
