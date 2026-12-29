package com.google.firebase.crashlytics.d.g;

import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.i.v f8129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8130b;

    b(com.google.firebase.crashlytics.d.i.v vVar, String str) {
        Objects.requireNonNull(vVar, "Null report");
        this.f8129a = vVar;
        Objects.requireNonNull(str, "Null sessionId");
        this.f8130b = str;
    }

    @Override // com.google.firebase.crashlytics.d.g.o
    public com.google.firebase.crashlytics.d.i.v b() {
        return this.f8129a;
    }

    @Override // com.google.firebase.crashlytics.d.g.o
    public String c() {
        return this.f8130b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f8129a.equals(oVar.b()) && this.f8130b.equals(oVar.c());
    }

    public int hashCode() {
        return ((this.f8129a.hashCode() ^ 1000003) * 1000003) ^ this.f8130b.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f8129a + ", sessionId=" + this.f8130b + "}";
    }
}
