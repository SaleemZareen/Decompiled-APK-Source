package com.bumptech.glide.load.engine;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class w implements com.bumptech.glide.load.f {
    private static final com.bumptech.glide.r.g<Class<?>, byte[]> j = new com.bumptech.glide.r.g<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f3301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.f f3302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.load.f f3303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3305f;
    private final Class<?> g;
    private final com.bumptech.glide.load.h h;
    private final com.bumptech.glide.load.k<?> i;

    w(com.bumptech.glide.load.engine.z.b bVar, com.bumptech.glide.load.f fVar, com.bumptech.glide.load.f fVar2, int i, int i2, com.bumptech.glide.load.k<?> kVar, Class<?> cls, com.bumptech.glide.load.h hVar) {
        this.f3301b = bVar;
        this.f3302c = fVar;
        this.f3303d = fVar2;
        this.f3304e = i;
        this.f3305f = i2;
        this.i = kVar;
        this.g = cls;
        this.h = hVar;
    }

    private byte[] c() {
        com.bumptech.glide.r.g<Class<?>, byte[]> gVar = j;
        byte[] bArrG = gVar.g(this.g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.g.getName().getBytes(com.bumptech.glide.load.f.f3347a);
        gVar.k(this.g, bytes);
        return bytes;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f3301b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f3304e).putInt(this.f3305f).array();
        this.f3303d.b(messageDigest);
        this.f3302c.b(messageDigest);
        messageDigest.update(bArr);
        com.bumptech.glide.load.k<?> kVar = this.i;
        if (kVar != null) {
            kVar.b(messageDigest);
        }
        this.h.b(messageDigest);
        messageDigest.update(c());
        this.f3301b.d(bArr);
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f3305f == wVar.f3305f && this.f3304e == wVar.f3304e && com.bumptech.glide.r.k.c(this.i, wVar.i) && this.g.equals(wVar.g) && this.f3302c.equals(wVar.f3302c) && this.f3303d.equals(wVar.f3303d) && this.h.equals(wVar.h);
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        int iHashCode = (((((this.f3302c.hashCode() * 31) + this.f3303d.hashCode()) * 31) + this.f3304e) * 31) + this.f3305f;
        com.bumptech.glide.load.k<?> kVar = this.i;
        if (kVar != null) {
            iHashCode = (iHashCode * 31) + kVar.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f3302c + ", signature=" + this.f3303d + ", width=" + this.f3304e + ", height=" + this.f3305f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
