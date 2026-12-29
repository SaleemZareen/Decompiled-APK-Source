package com.bumptech.glide.load.n.h;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.h;

/* JADX INFO: compiled from: DrawableBytesTranscoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<Bitmap, byte[]> f3553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e<com.bumptech.glide.load.n.g.c, byte[]> f3554c;

    public c(com.bumptech.glide.load.engine.z.e eVar, e<Bitmap, byte[]> eVar2, e<com.bumptech.glide.load.n.g.c, byte[]> eVar3) {
        this.f3552a = eVar;
        this.f3553b = eVar2;
        this.f3554c = eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static u<com.bumptech.glide.load.n.g.c> b(u<Drawable> uVar) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.n.h.e
    public u<byte[]> a(u<Drawable> uVar, h hVar) {
        Drawable drawable = uVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f3553b.a(com.bumptech.glide.load.n.c.d.c(((BitmapDrawable) drawable).getBitmap(), this.f3552a), hVar);
        }
        if (!(drawable instanceof com.bumptech.glide.load.n.g.c)) {
            return null;
        }
        e<com.bumptech.glide.load.n.g.c, byte[]> eVar = this.f3554c;
        b(uVar);
        return eVar.a(uVar, hVar);
    }
}
