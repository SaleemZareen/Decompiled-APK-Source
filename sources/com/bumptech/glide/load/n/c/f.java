package com.bumptech.glide.load.n.c;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ByteBufferBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements com.bumptech.glide.load.i<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f3466a;

    public f(k kVar) {
        this.f3466a = kVar;
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.u<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.load.h hVar) throws IOException {
        return this.f3466a.d(com.bumptech.glide.r.a.e(byteBuffer), i, i2, hVar);
    }

    @Override // com.bumptech.glide.load.i
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, com.bumptech.glide.load.h hVar) {
        return this.f3466a.n(byteBuffer);
    }
}
