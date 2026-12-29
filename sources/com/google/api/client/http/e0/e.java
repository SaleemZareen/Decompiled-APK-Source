package com.google.api.client.http.e0;

import b.d.b.a.d.x;
import java.net.URI;
import org.apache.http.client.p.f;

/* JADX INFO: compiled from: HttpExtensionMethod.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends f {
    private final String n;

    public e(String str, String str2) {
        x.d(str);
        this.n = str;
        L(URI.create(str2));
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return this.n;
    }
}
