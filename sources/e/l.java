package e;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: CertificatePinner.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f11450c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f11451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e.m0.l.c f11452b;

    /* JADX INFO: compiled from: CertificatePinner.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<b> f11453a = new ArrayList();

        public l a() {
            return new l(new LinkedHashSet(this.f11453a), null);
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f11454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f11455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f11456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final f.f f11457d;

        boolean a(String str) {
            if (!this.f11454a.startsWith("*.")) {
                return str.equals(this.f11455b);
            }
            int iIndexOf = str.indexOf(46);
            if ((str.length() - iIndexOf) - 1 == this.f11455b.length()) {
                String str2 = this.f11455b;
                if (str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length())) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11454a.equals(bVar.f11454a) && this.f11456c.equals(bVar.f11456c) && this.f11457d.equals(bVar.f11457d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((527 + this.f11454a.hashCode()) * 31) + this.f11456c.hashCode()) * 31) + this.f11457d.hashCode();
        }

        public String toString() {
            return this.f11456c + this.f11457d.a();
        }
    }

    l(Set<b> set, e.m0.l.c cVar) {
        this.f11451a = set;
        this.f11452b = cVar;
    }

    public static String c(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + e((X509Certificate) certificate).a();
    }

    static f.f d(X509Certificate x509Certificate) {
        return f.f.H(x509Certificate.getPublicKey().getEncoded()).M();
    }

    static f.f e(X509Certificate x509Certificate) {
        return f.f.H(x509Certificate.getPublicKey().getEncoded()).N();
    }

    public void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<b> listB = b(str);
        if (listB.isEmpty()) {
            return;
        }
        e.m0.l.c cVar = this.f11452b;
        if (cVar != null) {
            list = cVar.a(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listB.size();
            f.f fVarE = null;
            f.f fVarD = null;
            for (int i2 = 0; i2 < size2; i2++) {
                b bVar = listB.get(i2);
                if (bVar.f11456c.equals("sha256/")) {
                    if (fVarE == null) {
                        fVarE = e(x509Certificate);
                    }
                    if (bVar.f11457d.equals(fVarE)) {
                        return;
                    }
                } else {
                    if (!bVar.f11456c.equals("sha1/")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + bVar.f11456c);
                    }
                    if (fVarD == null) {
                        fVarD = d(x509Certificate);
                    }
                    if (bVar.f11457d.equals(fVarD)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(c(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size4 = listB.size();
        for (int i4 = 0; i4 < size4; i4++) {
            b bVar2 = listB.get(i4);
            sb.append("\n    ");
            sb.append(bVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    List<b> b(String str) {
        List<b> listEmptyList = Collections.emptyList();
        for (b bVar : this.f11451a) {
            if (bVar.a(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(bVar);
            }
        }
        return listEmptyList;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (Objects.equals(this.f11452b, lVar.f11452b) && this.f11451a.equals(lVar.f11451a)) {
                return true;
            }
        }
        return false;
    }

    l f(e.m0.l.c cVar) {
        return Objects.equals(this.f11452b, cVar) ? this : new l(this.f11451a, cVar);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f11452b) * 31) + this.f11451a.hashCode();
    }
}
