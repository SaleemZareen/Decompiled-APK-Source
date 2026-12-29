package org.apache.http.conn.ssl;

import java.io.IOException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: AbstractVerifier.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String[] f12533b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12534a = org.apache.commons.logging.h.n(getClass());

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f12533b = strArr;
        Arrays.sort(strArr);
    }

    public static int c(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i;
    }

    private static boolean d(String str, String str2, boolean z) {
        boolean zEndsWith;
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        String[] strArrSplit = lowerCase2.split("\\.");
        if (!(strArrSplit.length >= 3 && strArrSplit[0].endsWith("*") && (!z || e(strArrSplit)))) {
            return lowerCase.equals(lowerCase2);
        }
        String str3 = strArrSplit[0];
        if (str3.length() > 1) {
            String strSubstring = str3.substring(0, str3.length() - 1);
            zEndsWith = lowerCase.startsWith(strSubstring) && lowerCase.substring(strSubstring.length()).endsWith(lowerCase2.substring(str3.length()));
        } else {
            zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
        }
        if (zEndsWith) {
            return !z || c(lowerCase) == c(lowerCase2);
        }
        return false;
    }

    private static boolean e(String[] strArr) {
        return (strArr.length == 3 && strArr[2].length() == 2 && Arrays.binarySearch(f12533b, strArr[1]) >= 0) ? false : true;
    }

    @Override // org.apache.http.conn.ssl.i
    public final void b(String str, SSLSocket sSLSocket) throws IOException {
        org.apache.http.j0.a.i(str, "Host");
        SSLSession session = sSLSocket.getSession();
        if (session == null) {
            sSLSocket.getInputStream().available();
            session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.startHandshake();
                session = sSLSocket.getSession();
            }
        }
        f(str, (X509Certificate) session.getPeerCertificates()[0]);
    }

    public final void f(String str, X509Certificate x509Certificate) throws SSLException {
        List<h> listD = d.d(x509Certificate);
        ArrayList arrayList = new ArrayList();
        if (org.apache.http.conn.t.a.a(str) || org.apache.http.conn.t.a.b(str)) {
            for (h hVar : listD) {
                if (hVar.a() == 7) {
                    arrayList.add(hVar.b());
                }
            }
        } else {
            for (h hVar2 : listD) {
                if (hVar2.a() == 2) {
                    arrayList.add(hVar2.b());
                }
            }
        }
        String strC = d.c(x509Certificate.getSubjectX500Principal().getName("RFC2253"));
        a(str, strC != null ? new String[]{strC} : null, arrayList.isEmpty() ? null : (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void g(String str, String[] strArr, String[] strArr2, boolean z) throws SSLException {
        List<String> listAsList = null;
        String str2 = (strArr == null || strArr.length <= 0) ? null : strArr[0];
        if (strArr2 != null && strArr2.length > 0) {
            listAsList = Arrays.asList(strArr2);
        }
        String strE = org.apache.http.conn.t.a.b(str) ? d.e(str.toLowerCase(Locale.ROOT)) : str;
        if (listAsList != null) {
            for (String strE2 : listAsList) {
                if (org.apache.http.conn.t.a.b(strE2)) {
                    strE2 = d.e(strE2);
                }
                if (d(strE, strE2, z)) {
                    return;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + listAsList);
        }
        if (str2 == null) {
            throw new SSLException("Certificate subject for <" + str + "> doesn't contain a common name and does not have alternative names");
        }
        if (d(strE, org.apache.http.conn.t.a.b(str2) ? d.e(str2) : str2, z)) {
            return;
        }
        throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            f(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException e2) {
            if (this.f12534a.d()) {
                this.f12534a.b(e2.getMessage(), e2);
            }
            return false;
        }
    }
}
