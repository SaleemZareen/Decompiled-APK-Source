package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes.dex */
class e<DataType> implements com.bumptech.glide.load.engine.a0.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.d<DataType> f3228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f3229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.h f3230c;

    e(com.bumptech.glide.load.d<DataType> dVar, DataType datatype, com.bumptech.glide.load.h hVar) {
        this.f3228a = dVar;
        this.f3229b = datatype;
        this.f3230c = hVar;
    }

    @Override // com.bumptech.glide.load.engine.a0.a.b
    public boolean a(File file) {
        return this.f3228a.a(this.f3229b, file, this.f3230c);
    }
}
