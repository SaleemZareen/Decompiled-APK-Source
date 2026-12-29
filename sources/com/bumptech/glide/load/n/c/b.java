package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements com.bumptech.glide.load.j<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.j<Bitmap> f3461b;

    public b(com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.j<Bitmap> jVar) {
        this.f3460a = eVar;
        this.f3461b = jVar;
    }

    @Override // com.bumptech.glide.load.j
    public com.bumptech.glide.load.c b(com.bumptech.glide.load.h hVar) {
        return this.f3461b.b(hVar);
    }

    @Override // com.bumptech.glide.load.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(com.bumptech.glide.load.engine.u<BitmapDrawable> uVar, File file, com.bumptech.glide.load.h hVar) {
        return this.f3461b.a((Bitmap) new d(uVar.get().getBitmap(), this.f3460a), file, hVar);
    }
}
