package com.bumptech.glide.load.n.d;

import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.r.j;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements u<byte[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f3517f;

    public b(byte[] bArr) {
        j.d(bArr);
        this.f3517f = bArr;
    }

    @Override // com.bumptech.glide.load.engine.u
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f3517f;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
    }

    @Override // com.bumptech.glide.load.engine.u
    public int e() {
        return this.f3517f.length;
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<byte[]> f() {
        return byte[].class;
    }
}
