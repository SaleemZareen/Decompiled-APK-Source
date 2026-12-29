package com.bumptech.glide.load.n.g;

import com.bumptech.glide.load.engine.q;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends com.bumptech.glide.load.n.e.b<c> implements q {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.n.e.b, com.bumptech.glide.load.engine.q
    public void a() {
        ((c) this.f3519f).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
        ((c) this.f3519f).stop();
        ((c) this.f3519f).k();
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return ((c) this.f3519f).i();
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<c> f() {
        return c.class;
    }
}
