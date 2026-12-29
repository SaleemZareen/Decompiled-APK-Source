package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends l {
    public i(String str) {
        L(URI.create(str));
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "OPTIONS";
    }
}
