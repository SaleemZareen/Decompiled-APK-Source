package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.e.a<g<?>, Object> f3353b = new com.bumptech.glide.r.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(g<T> gVar, Object obj, MessageDigest messageDigest) {
        gVar.g(obj, messageDigest);
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        for (int i = 0; i < this.f3353b.size(); i++) {
            f(this.f3353b.i(i), this.f3353b.m(i), messageDigest);
        }
    }

    public <T> T c(g<T> gVar) {
        return this.f3353b.containsKey(gVar) ? (T) this.f3353b.get(gVar) : gVar.c();
    }

    public void d(h hVar) {
        this.f3353b.j(hVar.f3353b);
    }

    public <T> h e(g<T> gVar, T t) {
        this.f3353b.put(gVar, t);
        return this;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f3353b.equals(((h) obj).f3353b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f3353b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f3353b + '}';
    }
}
