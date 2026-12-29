package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpHead.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends l {
    public h(URI uri) {
        L(uri);
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "HEAD";
    }

    public h(String str) {
        L(URI.create(str));
    }
}
