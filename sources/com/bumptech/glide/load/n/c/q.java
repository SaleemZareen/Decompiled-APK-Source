package com.bumptech.glide.load.n.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: LazyBitmapDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements com.bumptech.glide.load.engine.u<BitmapDrawable>, com.bumptech.glide.load.engine.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Resources f3495f;
    private final com.bumptech.glide.load.engine.u<Bitmap> g;

    private q(Resources resources, com.bumptech.glide.load.engine.u<Bitmap> uVar) {
        com.bumptech.glide.r.j.d(resources);
        this.f3495f = resources;
        com.bumptech.glide.r.j.d(uVar);
        this.g = uVar;
    }

    public static com.bumptech.glide.load.engine.u<BitmapDrawable> c(Resources resources, com.bumptech.glide.load.engine.u<Bitmap> uVar) {
        if (uVar == null) {
            return null;
        }
        return new q(resources, uVar);
    }

    @Override // com.bumptech.glide.load.engine.q
    public void a() {
        com.bumptech.glide.load.engine.u<Bitmap> uVar = this.g;
        if (uVar instanceof com.bumptech.glide.load.engine.q) {
            ((com.bumptech.glide.load.engine.q) uVar).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f3495f, this.g.get());
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
        this.g.d();
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return this.g.e();
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<BitmapDrawable> f() {
        return BitmapDrawable.class;
    }
}
