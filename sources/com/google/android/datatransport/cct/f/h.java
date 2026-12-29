package com.google.android.datatransport.cct.f;

/* JADX INFO: compiled from: AutoValue_LogResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4544a;

    h(long j) {
        this.f4544a = j;
    }

    @Override // com.google.android.datatransport.cct.f.n
    public long c() {
        return this.f4544a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f4544a == ((n) obj).c();
    }

    public int hashCode() {
        long j = this.f4544a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f4544a + "}";
    }
}
