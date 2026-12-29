package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: StrictHostnameVerifier.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class g extends a {
    static {
        new g();
    }

    @Override // org.apache.http.conn.ssl.i
    public final void a(String str, String[] strArr, String[] strArr2) throws SSLException {
        g(str, strArr, strArr2, true);
    }

    public final String toString() {
        return "STRICT";
    }
}
