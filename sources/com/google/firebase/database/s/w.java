package com.google.firebase.database.s;

/* JADX INFO: compiled from: Tag.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8969a;

    public w(long j) {
        this.f8969a = j;
    }

    public long a() {
        return this.f8969a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w.class == obj.getClass() && this.f8969a == ((w) obj).f8969a;
    }

    public int hashCode() {
        long j = this.f8969a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return "Tag{tagNumber=" + this.f8969a + '}';
    }
}
