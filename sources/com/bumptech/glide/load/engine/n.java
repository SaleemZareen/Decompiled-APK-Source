package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: classes.dex */
class n implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f3291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f3292f;
    private final com.bumptech.glide.load.f g;
    private final Map<Class<?>, com.bumptech.glide.load.k<?>> h;
    private final com.bumptech.glide.load.h i;
    private int j;

    n(Object obj, com.bumptech.glide.load.f fVar, int i, int i2, Map<Class<?>, com.bumptech.glide.load.k<?>> map, Class<?> cls, Class<?> cls2, com.bumptech.glide.load.h hVar) {
        com.bumptech.glide.r.j.d(obj);
        this.f3288b = obj;
        com.bumptech.glide.r.j.e(fVar, "Signature must not be null");
        this.g = fVar;
        this.f3289c = i;
        this.f3290d = i2;
        com.bumptech.glide.r.j.d(map);
        this.h = map;
        com.bumptech.glide.r.j.e(cls, "Resource class must not be null");
        this.f3291e = cls;
        com.bumptech.glide.r.j.e(cls2, "Transcode class must not be null");
        this.f3292f = cls2;
        com.bumptech.glide.r.j.d(hVar);
        this.i = hVar;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f3288b.equals(nVar.f3288b) && this.g.equals(nVar.g) && this.f3290d == nVar.f3290d && this.f3289c == nVar.f3289c && this.h.equals(nVar.h) && this.f3291e.equals(nVar.f3291e) && this.f3292f.equals(nVar.f3292f) && this.i.equals(nVar.i);
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f3288b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = (iHashCode * 31) + this.g.hashCode();
            this.j = iHashCode2;
            int i = (iHashCode2 * 31) + this.f3289c;
            this.j = i;
            int i2 = (i * 31) + this.f3290d;
            this.j = i2;
            int iHashCode3 = (i2 * 31) + this.h.hashCode();
            this.j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f3291e.hashCode();
            this.j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f3292f.hashCode();
            this.j = iHashCode5;
            this.j = (iHashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f3288b + ", width=" + this.f3289c + ", height=" + this.f3290d + ", resourceClass=" + this.f3291e + ", transcodeClass=" + this.f3292f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
