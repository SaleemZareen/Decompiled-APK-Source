package com.bumptech.glide.r;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f3642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f3643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f3644c;

    public i() {
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f3642a = cls;
        this.f3643b = cls2;
        this.f3644c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f3642a.equals(iVar.f3642a) && this.f3643b.equals(iVar.f3643b) && k.c(this.f3644c, iVar.f3644c);
    }

    public int hashCode() {
        int iHashCode = ((this.f3642a.hashCode() * 31) + this.f3643b.hashCode()) * 31;
        Class<?> cls = this.f3644c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f3642a + ", second=" + this.f3643b + '}';
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
