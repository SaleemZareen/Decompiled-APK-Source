package com.bumptech.glide.load.engine.a0;

import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.engine.a0.a.InterfaceC0117a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3193b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.f3192a = j;
        this.f3193b = aVar;
    }

    @Override // com.bumptech.glide.load.engine.a0.a.InterfaceC0117a
    public com.bumptech.glide.load.engine.a0.a b() {
        File fileA = this.f3193b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.mkdirs() || (fileA.exists() && fileA.isDirectory())) {
            return e.c(fileA, this.f3192a);
        }
        return null;
    }
}
