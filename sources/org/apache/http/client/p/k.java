package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpPut.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends f {
    public k(String str) {
        L(URI.create(str));
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "PUT";
    }
}
