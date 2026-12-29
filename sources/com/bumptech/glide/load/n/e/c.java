package com.bumptech.glide.load.n.e;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.u;

/* JADX INFO: compiled from: NonOwnedDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends b<Drawable> {
    private c(Drawable drawable) {
        super(drawable);
    }

    static u<Drawable> c(Drawable drawable) {
        if (drawable != null) {
            return new c(drawable);
        }
        return null;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return Math.max(1, this.f3519f.getIntrinsicWidth() * this.f3519f.getIntrinsicHeight() * 4);
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<Drawable> f() {
        return this.f3519f.getClass();
    }
}
