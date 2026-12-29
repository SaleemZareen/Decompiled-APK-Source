package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpGet.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends l {
    public g(URI uri) {
        L(uri);
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "GET";
    }

    public g(String str) {
        L(URI.create(str));
    }
}
