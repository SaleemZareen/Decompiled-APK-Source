package com.bumptech.glide.load.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: ResourceCacheGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class v implements f, com.bumptech.glide.load.l.d.a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f.a f3300f;
    private final g<?> g;
    private int h;
    private int i = -1;
    private com.bumptech.glide.load.f j;
    private List<com.bumptech.glide.load.m.n<File, ?>> k;
    private int l;
    private volatile com.bumptech.glide.load.m.n.a<?> m;
    private File n;
    private w o;

    v(g<?> gVar, f.a aVar) {
        this.g = gVar;
        this.f3300f = aVar;
    }

    private boolean a() {
        return this.l < this.k.size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean b() {
        List<com.bumptech.glide.load.f> listC = this.g.c();
        boolean z = false;
        if (listC.isEmpty()) {
            return false;
        }
        List<Class<?>> listM = this.g.m();
        if (listM.isEmpty()) {
            if (File.class.equals(this.g.q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.g.i() + " to " + this.g.q());
        }
        while (true) {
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
            if (i2 >= listM.size()) {
                int i3 = this.h + 1;
                this.h = i3;
                if (i3 >= listC.size()) {
                    return false;
                }
                this.i = 0;
            }
            com.bumptech.glide.load.f fVar = listC.get(this.h);
            Class<?> cls = listM.get(this.i);
            this.o = new w(this.g.b(), fVar, this.g.o(), this.g.s(), this.g.f(), this.g.r(cls), cls, this.g.k());
            File fileB = this.g.d().b(this.o);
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
        this.f3300f.g(this.o, exc, this.m.f3411c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE);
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
        this.f3300f.h(this.j, obj, this.m.f3411c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE, this.o);
    }
}
