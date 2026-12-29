package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class v implements com.bumptech.glide.load.i<Bitmap, Bitmap> {

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements com.bumptech.glide.load.engine.u<Bitmap> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Bitmap f3507f;

        a(Bitmap bitmap) {
            this.f3507f = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f3507f;
        }

        @Override // com.bumptech.glide.load.engine.u
        public void d() {
        }

        @Override // com.bumptech.glide.load.engine.u
        public int e() {
            return com.bumptech.glide.r.k.g(this.f3507f);
        }

        @Override // com.bumptech.glide.load.engine.u
        public Class<Bitmap> f() {
            return Bitmap.class;
        }
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> a(Bitmap bitmap, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new a(bitmap);
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, com.bumptech.glide.load.h hVar) {
        return true;
    }
}
