package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.engine.u<Bitmap>, com.bumptech.glide.load.engine.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bitmap f3465f;
    private final com.bumptech.glide.load.engine.z.e g;

    public d(Bitmap bitmap, com.bumptech.glide.load.engine.z.e eVar) {
        com.bumptech.glide.r.j.e(bitmap, "Bitmap must not be null");
        this.f3465f = bitmap;
        com.bumptech.glide.r.j.e(eVar, "BitmapPool must not be null");
        this.g = eVar;
    }

    public static d c(Bitmap bitmap, com.bumptech.glide.load.engine.z.e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new d(bitmap, eVar);
    }

    @Override // com.bumptech.glide.load.engine.q
    public void a() {
        this.f3465f.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f3465f;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
        this.g.d(this.f3465f);
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return com.bumptech.glide.r.k.g(this.f3465f);
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<Bitmap> f() {
        return Bitmap.class;
    }
}
