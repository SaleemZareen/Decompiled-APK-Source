package org.apache.http.impl.auth;

/* JADX INFO: compiled from: KerberosSchemeFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements org.apache.http.auth.d, org.apache.http.auth.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12644b;

    public j(boolean z, boolean z2) {
        this.f12643a = z;
        this.f12644b = z2;
    }

    @Override // org.apache.http.auth.d
    public org.apache.http.auth.c a(org.apache.http.g0.e eVar) {
        return new i(this.f12643a, this.f12644b);
    }

    @Override // org.apache.http.auth.e
    public org.apache.http.auth.c b(org.apache.http.i0.e eVar) {
        return new i(this.f12643a, this.f12644b);
    }

    public j() {
        this(true, true);
    }
}
