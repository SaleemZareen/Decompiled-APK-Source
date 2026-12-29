package okhttp3.internal.connection;

import e.p;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpecSelector.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p> f12275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12276b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12278d;

    c(List<p> list) {
        this.f12275a = list;
    }

    private boolean c(SSLSocket sSLSocket) {
        for (int i = this.f12276b; i < this.f12275a.size(); i++) {
            if (this.f12275a.get(i).c(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    p a(SSLSocket sSLSocket) throws IOException {
        p pVar;
        int i = this.f12276b;
        int size = this.f12275a.size();
        while (true) {
            if (i >= size) {
                pVar = null;
                break;
            }
            pVar = this.f12275a.get(i);
            if (pVar.c(sSLSocket)) {
                this.f12276b = i + 1;
                break;
            }
            i++;
        }
        if (pVar != null) {
            this.f12277c = c(sSLSocket);
            e.m0.c.f11467a.c(pVar, sSLSocket, this.f12278d);
            return pVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f12278d + ", modes=" + this.f12275a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    boolean b(IOException iOException) {
        this.f12278d = true;
        if (!this.f12277c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return iOException instanceof SSLException;
    }
}
