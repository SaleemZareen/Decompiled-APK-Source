package com.google.firebase.database.s.g0;

/* JADX INFO: compiled from: TrackedQuery.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.firebase.database.s.i0.i f8789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8792e;

    public h(long j, com.google.firebase.database.s.i0.i iVar, long j2, boolean z, boolean z2) {
        this.f8788a = j;
        if (iVar.g() && !iVar.f()) {
            throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
        }
        this.f8789b = iVar;
        this.f8790c = j2;
        this.f8791d = z;
        this.f8792e = z2;
    }

    public h a(boolean z) {
        return new h(this.f8788a, this.f8789b, this.f8790c, this.f8791d, z);
    }

    public h b() {
        return new h(this.f8788a, this.f8789b, this.f8790c, true, this.f8792e);
    }

    public h c(long j) {
        return new h(this.f8788a, this.f8789b, j, this.f8791d, this.f8792e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != h.class) {
            return false;
        }
        h hVar = (h) obj;
        return this.f8788a == hVar.f8788a && this.f8789b.equals(hVar.f8789b) && this.f8790c == hVar.f8790c && this.f8791d == hVar.f8791d && this.f8792e == hVar.f8792e;
    }

    public int hashCode() {
        return (((((((Long.valueOf(this.f8788a).hashCode() * 31) + this.f8789b.hashCode()) * 31) + Long.valueOf(this.f8790c).hashCode()) * 31) + Boolean.valueOf(this.f8791d).hashCode()) * 31) + Boolean.valueOf(this.f8792e).hashCode();
    }

    public String toString() {
        return "TrackedQuery{id=" + this.f8788a + ", querySpec=" + this.f8789b + ", lastUse=" + this.f8790c + ", complete=" + this.f8791d + ", active=" + this.f8792e + "}";
    }
}
