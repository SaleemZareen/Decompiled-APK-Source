package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: DataCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f, com.bumptech.glide.load.l.d.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<com.bumptech.glide.load.f> f3224f;
    private final g<?> g;
    private final f.a h;
    private int i;
    private com.bumptech.glide.load.f j;
    private List<com.bumptech.glide.load.m.n<File, ?>> k;
    private int l;
    private volatile com.bumptech.glide.load.m.n.a<?> m;
    private File n;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.l < this.k.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        while (true) {
            boolean z = false;
            if (this.k != null && a()) {
                this.m = null;
                while (!z && a()) {
                    List<com.bumptech.glide.load.m.n<File, ?>> list = this.k;
                    int i = this.l;
                    this.l = i + 1;
                    this.m = list.get(i).a(this.n, this.g.s(), this.g.f(), this.g.k());
                    if (this.m != null && this.g.t(this.m.f3411c.a())) {
                        this.m.f3411c.f(this.g.l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.i + 1;
            this.i = i2;
            if (i2 >= this.f3224f.size()) {
                return false;
            }
            com.bumptech.glide.load.f fVar = this.f3224f.get(this.i);
            File fileB = this.g.d().b(new d(fVar, this.g.o()));
            this.n = fileB;
            if (fileB != null) {
                this.j = fVar;
                this.k = this.g.j(fileB);
                this.l = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.l.d.a
    public void c(Exception exc) {
        this.h.g(this.j, exc, this.m.f3411c, com.bumptech.glide.load.a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        com.bumptech.glide.load.m.n.a<?> aVar = this.m;
        if (aVar != null) {
            aVar.f3411c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.l.d.a
    public void d(Object obj) {
        this.h.h(this.j, obj, this.m.f3411c, com.bumptech.glide.load.a.DATA_DISK_CACHE, this.j);
    }

    c(List<com.bumptech.glide.load.f> list, g<?> gVar, f.a aVar) {
        this.i = -1;
        this.f3224f = list;
        this.g = gVar;
        this.h = aVar;
    }
}
