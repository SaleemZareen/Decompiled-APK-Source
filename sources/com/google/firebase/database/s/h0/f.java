package com.google.firebase.database.s.h0;

/* JADX INFO: compiled from: OffsetClock.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8808b;

    public f(a aVar, long j) {
        this.f8808b = 0L;
        this.f8807a = aVar;
        this.f8808b = j;
    }

    @Override // com.google.firebase.database.s.h0.a
    public long a() {
        return this.f8807a.a() + this.f8808b;
    }

    public void b(long j) {
        this.f8808b = j;
    }
}
