package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements com.bumptech.glide.load.i<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.n.e.d f3497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.e f3498b;

    public s(com.bumptech.glide.load.n.e.d dVar, com.bumptech.glide.load.engine.z.e eVar) {
        this.f3497a = dVar;
        this.f3498b = eVar;
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> a(Uri uri, int i, int i2, com.bumptech.glide.load.h hVar) {
        com.bumptech.glide.load.engine.u<Drawable> uVarA = this.f3497a.a(uri, i, i2, hVar);
        if (uVarA == null) {
            return null;
        }
        return l.a(this.f3498b, uVarA.get(), i, i2);
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, com.bumptech.glide.load.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
