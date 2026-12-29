package com.google.firebase.q;

import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_LibraryVersion.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9500b;

    a(String str, String str2) {
        Objects.requireNonNull(str, "Null libraryName");
        this.f9499a = str;
        Objects.requireNonNull(str2, "Null version");
        this.f9500b = str2;
    }

    @Override // com.google.firebase.q.f
    public String b() {
        return this.f9499a;
    }

    @Override // com.google.firebase.q.f
    public String c() {
        return this.f9500b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f9499a.equals(fVar.b()) && this.f9500b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.f9499a.hashCode() ^ 1000003) * 1000003) ^ this.f9500b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f9499a + ", version=" + this.f9500b + "}";
    }
}
