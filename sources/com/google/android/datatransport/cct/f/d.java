package com.google.android.datatransport.cct.f;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_BatchedLogRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<m> f4515a;

    d(List<m> list) {
        Objects.requireNonNull(list, "Null logRequests");
        this.f4515a = list;
    }

    @Override // com.google.android.datatransport.cct.f.j
    public List<m> c() {
        return this.f4515a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            return this.f4515a.equals(((j) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f4515a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f4515a + "}";
    }
}
