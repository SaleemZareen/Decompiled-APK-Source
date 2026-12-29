package e;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: Handshake.java */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f11566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f11567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Certificate> f11568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Certificate> f11569d;

    private x(l0 l0Var, m mVar, List<Certificate> list, List<Certificate> list2) {
        this.f11566a = l0Var;
        this.f11567b = mVar;
        this.f11568c = list;
        this.f11569d = list2;
    }

    public static x b(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        m mVarA = m.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        l0 l0VarA = l0.a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listT = peerCertificates != null ? e.m0.e.t(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new x(l0VarA, mVarA, listT, localCertificates != null ? e.m0.e.t(localCertificates) : Collections.emptyList());
    }

    private List<String> c(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }

    public m a() {
        return this.f11567b;
    }

    public List<Certificate> d() {
        return this.f11568c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f11566a.equals(xVar.f11566a) && this.f11567b.equals(xVar.f11567b) && this.f11568c.equals(xVar.f11568c) && this.f11569d.equals(xVar.f11569d);
    }

    public int hashCode() {
        return ((((((527 + this.f11566a.hashCode()) * 31) + this.f11567b.hashCode()) * 31) + this.f11568c.hashCode()) * 31) + this.f11569d.hashCode();
    }

    public String toString() {
        return "Handshake{tlsVersion=" + this.f11566a + " cipherSuite=" + this.f11567b + " peerCertificates=" + c(this.f11568c) + " localCertificates=" + c(this.f11569d) + '}';
    }
}
