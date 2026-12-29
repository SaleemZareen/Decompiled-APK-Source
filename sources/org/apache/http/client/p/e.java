package org.apache.http.client.p;

import java.net.URI;

/* JADX INFO: compiled from: HttpDelete.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends l {
    public e(String str) {
        L(URI.create(str));
    }

    @Override // org.apache.http.client.p.l, org.apache.http.client.p.n
    public String e() {
        return "DELETE";
    }
}
