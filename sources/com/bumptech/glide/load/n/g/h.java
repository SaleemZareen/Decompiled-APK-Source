package com.bumptech.glide.load.n.g;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.u;

/* JADX INFO: compiled from: GifFrameResourceDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements com.bumptech.glide.load.i<com.bumptech.glide.l.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3543a;

    public h(com.bumptech.glide.load.engine.z.e eVar) {
        this.f3543a = eVar;
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u<Bitmap> a(com.bumptech.glide.l.a aVar, int i, int i2, com.bumptech.glide.load.h hVar) {
        return com.bumptech.glide.load.n.c.d.c(aVar.b(), this.f3543a);
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(com.bumptech.glide.l.a aVar, com.bumptech.glide.load.h hVar) {
        return true;
    }
}
