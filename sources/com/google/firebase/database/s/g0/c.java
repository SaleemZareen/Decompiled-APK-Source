package com.google.firebase.database.s.g0;

/* JADX INFO: compiled from: LRUCachePolicy.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8780a;

    public c(long j) {
        this.f8780a = j;
    }

    @Override // com.google.firebase.database.s.g0.a
    public boolean a(long j, long j2) {
        return j > this.f8780a || j2 > 1000;
    }

    @Override // com.google.firebase.database.s.g0.a
    public float b() {
        return 0.2f;
    }

    @Override // com.google.firebase.database.s.g0.a
    public long c() {
        return 1000L;
    }

    @Override // com.google.firebase.database.s.g0.a
    public boolean d(long j) {
        return j > 1000;
    }
}
