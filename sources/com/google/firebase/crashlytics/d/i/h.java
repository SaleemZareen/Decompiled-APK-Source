package com.google.firebase.crashlytics.d.i;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application_Organization.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends v.d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8382a;

    @Override // com.google.firebase.crashlytics.d.i.v.d.a.b
    public String a() {
        return this.f8382a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.a.b) {
            return this.f8382a.equals(((v.d.a.b) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f8382a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f8382a + "}";
    }
}
