package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpTrace.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends l {
    public m(String str) {
        L(URI.create(str));
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "TRACE";
    }
}
