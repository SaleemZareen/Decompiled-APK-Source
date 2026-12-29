package org.apache.http.impl.auth;

/* JADX INFO: compiled from: SPNegoSchemeFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class q implements org.apache.http.auth.d, org.apache.http.auth.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12681b;

    public q(boolean z, boolean z2) {
        this.f12680a = z;
        this.f12681b = z2;
    }

    @Override // org.apache.http.auth.d
    public org.apache.http.auth.c a(org.apache.http.g0.e eVar) {
        return new p(this.f12680a, this.f12681b);
    }

    @Override // org.apache.http.auth.e
    public org.apache.http.auth.c b(org.apache.http.i0.e eVar) {
        return new p(this.f12680a, this.f12681b);
    }

    public q() {
        this(true, true);
    }
}
