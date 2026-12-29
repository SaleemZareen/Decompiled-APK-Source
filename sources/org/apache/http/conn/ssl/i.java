package org.apache.http.conn.ssl;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: X509HostnameVerifier.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface i extends HostnameVerifier {
    void a(String str, String[] strArr, String[] strArr2) throws SSLException;

    void b(String str, SSLSocket sSLSocket) throws IOException;
}
