package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: BrowserCompatHostnameVerifier.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class c extends a {
    static {
        new c();
    }

    @Override // org.apache.http.conn.ssl.i
    public final void a(String str, String[] strArr, String[] strArr2) throws SSLException {
        g(str, strArr, strArr2, false);
    }

    public final String toString() {
        return "BROWSER_COMPATIBLE";
    }
}
