package org.apache.http.impl.auth;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: BasicSchemeFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements org.apache.http.auth.d, org.apache.http.auth.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Charset f12636a;

    public c(Charset charset) {
        this.f12636a = charset;
    }

    @Override // org.apache.http.auth.d
    public org.apache.http.auth.c a(org.apache.http.g0.e eVar) {
        return new b();
    }

    @Override // org.apache.http.auth.e
    public org.apache.http.auth.c b(org.apache.http.i0.e eVar) {
        return new b(this.f12636a);
    }

    public c() {
        this(null);
    }
}
