package com.bumptech.glide.load.n.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a<DataType> implements com.bumptech.glide.load.i<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.i<DataType, Bitmap> f3458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f3459b;

    public a(Resources resources, com.bumptech.glide.load.i<DataType, Bitmap> iVar) {
        com.bumptech.glide.r.j.d(resources);
        this.f3459b = resources;
        com.bumptech.glide.r.j.d(iVar);
        this.f3458a = iVar;
    }

    @Override // com.bumptech.glide.load.i
    public com.bumptech.glide.load.engine.u<BitmapDrawable> a(DataType datatype, int i, int i2, com.bumptech.glide.load.h hVar) throws IOException {
        return q.c(this.f3459b, this.f3458a.a(datatype, i, i2, hVar));
    }

    @Override // com.bumptech.glide.load.i
    public boolean b(DataType datatype, com.bumptech.glide.load.h hVar) throws IOException {
        return this.f3458a.b(datatype, hVar);
    }
}
