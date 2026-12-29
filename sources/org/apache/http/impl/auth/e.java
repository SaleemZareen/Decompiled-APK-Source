package org.apache.http.impl.auth;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: DigestSchemeFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements org.apache.http.auth.d, org.apache.http.auth.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Charset f12637a;

    public e(Charset charset) {
        this.f12637a = charset;
    }

    @Override // org.apache.http.auth.d
    public org.apache.http.auth.c a(org.apache.http.g0.e eVar) {
        return new d();
    }

    @Override // org.apache.http.auth.e
    public org.apache.http.auth.c b(org.apache.http.i0.e eVar) {
        return new d(this.f12637a);
    }

    public e() {
        this(null);
    }
}
