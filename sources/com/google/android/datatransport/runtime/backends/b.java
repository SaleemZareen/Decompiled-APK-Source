package com.google.android.datatransport.runtime.backends;

import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_BackendResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f4557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4558b;

    b(g.a aVar, long j) {
        Objects.requireNonNull(aVar, "Null status");
        this.f4557a = aVar;
        this.f4558b = j;
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    public long b() {
        return this.f4558b;
    }

    @Override // com.google.android.datatransport.runtime.backends.g
    public g.a c() {
        return this.f4557a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4557a.equals(gVar.c()) && this.f4558b == gVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f4557a.hashCode() ^ 1000003) * 1000003;
        long j = this.f4558b;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f4557a + ", nextRequestWaitMillis=" + this.f4558b + "}";
    }
}
