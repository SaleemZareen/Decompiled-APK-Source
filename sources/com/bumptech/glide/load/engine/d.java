package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.f f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.f f3227c;

    d(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.f fVar2) {
        this.f3226b = fVar;
        this.f3227c = fVar2;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        this.f3226b.b(messageDigest);
        this.f3227c.b(messageDigest);
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3226b.equals(dVar.f3226b) && this.f3227c.equals(dVar.f3227c);
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return (this.f3226b.hashCode() * 31) + this.f3227c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f3226b + ", signature=" + this.f3227c + '}';
    }
}
