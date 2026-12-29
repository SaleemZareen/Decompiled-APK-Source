package org.apache.http.impl.auth;

import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: DigestScheme.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends o {
    private static final char[] o = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final long serialVersionUID = 3883908186234566916L;
    private boolean i;
    private String j;
    private long k;
    private String l;
    private String m;
    private String n;

    public d(Charset charset) {
        super(charset);
        this.i = false;
    }

    public static String n() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return q(bArr);
    }

    private org.apache.http.d o(org.apache.http.auth.l lVar, org.apache.http.o oVar) throws AuthenticationException {
        String str;
        byte b2;
        MessageDigest messageDigest;
        String str2;
        String str3;
        byte b3;
        String string;
        String str4;
        String strL = l("uri");
        String strL2 = l("realm");
        String strL3 = l("nonce");
        String strL4 = l("opaque");
        String strL5 = l("methodname");
        String strL6 = l("algorithm");
        if (strL6 == null) {
            strL6 = "MD5";
        }
        HashSet hashSet = new HashSet(8);
        String str5 = "MD5";
        String strL7 = l("qop");
        if (strL7 != null) {
            str = "qop";
            for (StringTokenizer stringTokenizer = new StringTokenizer(strL7, ","); stringTokenizer.hasMoreTokens(); stringTokenizer = stringTokenizer) {
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.ROOT));
            }
            b2 = ((oVar instanceof org.apache.http.k) && hashSet.contains("auth-int")) ? (byte) 1 : hashSet.contains("auth") ? (byte) 2 : (byte) -1;
        } else {
            str = "qop";
            b2 = 0;
        }
        if (b2 == -1) {
            throw new AuthenticationException("None of the qop methods is supported: " + strL7);
        }
        String strL8 = l("charset");
        if (strL8 == null) {
            strL8 = "ISO-8859-1";
        }
        if (!strL6.equalsIgnoreCase("MD5-sess")) {
            str5 = strL6;
        }
        try {
            MessageDigest messageDigestP = p(str5);
            String name = lVar.b().getName();
            String strA = lVar.a();
            if (strL3.equals(this.j)) {
                this.k++;
            } else {
                this.k = 1L;
                this.l = null;
                this.j = strL3;
            }
            StringBuilder sb = new StringBuilder(256);
            Formatter formatter = new Formatter(sb, Locale.US);
            formatter.format("%08x", Long.valueOf(this.k));
            formatter.close();
            String string2 = sb.toString();
            if (this.l == null) {
                this.l = n();
            }
            this.m = null;
            this.n = null;
            if (strL6.equalsIgnoreCase("MD5-sess")) {
                sb.setLength(0);
                sb.append(name);
                sb.append(':');
                sb.append(strL2);
                sb.append(':');
                sb.append(strA);
                messageDigest = messageDigestP;
                String strQ = q(messageDigest.digest(org.apache.http.j0.f.b(sb.toString(), strL8)));
                sb.setLength(0);
                sb.append(strQ);
                sb.append(':');
                sb.append(strL3);
                sb.append(':');
                sb.append(this.l);
                this.m = sb.toString();
            } else {
                messageDigest = messageDigestP;
                sb.setLength(0);
                sb.append(name);
                sb.append(':');
                sb.append(strL2);
                sb.append(':');
                sb.append(strA);
                this.m = sb.toString();
            }
            String strQ2 = q(messageDigest.digest(org.apache.http.j0.f.b(this.m, strL8)));
            if (b2 == 2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strL5);
                sb2.append(':');
                str2 = strL;
                sb2.append(str2);
                this.n = sb2.toString();
                str3 = "auth";
            } else {
                str2 = strL;
                if (b2 == 1) {
                    org.apache.http.j jVarC = oVar instanceof org.apache.http.k ? ((org.apache.http.k) oVar).c() : null;
                    if (jVarC == null || jVarC.l()) {
                        str3 = "auth";
                        h hVar = new h(messageDigest);
                        if (jVarC != null) {
                            try {
                                jVarC.a(hVar);
                            } catch (IOException e2) {
                                throw new AuthenticationException("I/O error reading entity content", e2);
                            }
                        }
                        hVar.close();
                        this.n = strL5 + ':' + str2 + ':' + q(hVar.a());
                        b3 = b2;
                    } else {
                        str3 = "auth";
                        if (!hashSet.contains(str3)) {
                            throw new AuthenticationException("Qop auth-int cannot be used with a non-repeatable entity");
                        }
                        this.n = strL5 + ':' + str2;
                        b3 = 2;
                    }
                    b2 = b3;
                } else {
                    str3 = "auth";
                    this.n = strL5 + ':' + str2;
                }
            }
            String strQ3 = q(messageDigest.digest(org.apache.http.j0.f.b(this.n, strL8)));
            if (b2 == 0) {
                sb.setLength(0);
                sb.append(strQ2);
                sb.append(':');
                sb.append(strL3);
                sb.append(':');
                sb.append(strQ3);
                string = sb.toString();
            } else {
                sb.setLength(0);
                sb.append(strQ2);
                sb.append(':');
                sb.append(strL3);
                sb.append(':');
                sb.append(string2);
                sb.append(':');
                sb.append(this.l);
                sb.append(':');
                sb.append(b2 == 1 ? "auth-int" : str3);
                sb.append(':');
                sb.append(strQ3);
                string = sb.toString();
            }
            String strQ4 = q(messageDigest.digest(org.apache.http.j0.f.a(string)));
            org.apache.http.j0.d dVar = new org.apache.http.j0.d(128);
            if (h()) {
                dVar.b("Proxy-Authorization");
            } else {
                dVar.b("Authorization");
            }
            dVar.b(": Digest ");
            ArrayList arrayList = new ArrayList(20);
            arrayList.add(new org.apache.http.f0.l("username", name));
            arrayList.add(new org.apache.http.f0.l("realm", strL2));
            arrayList.add(new org.apache.http.f0.l("nonce", strL3));
            arrayList.add(new org.apache.http.f0.l("uri", str2));
            arrayList.add(new org.apache.http.f0.l("response", strQ4));
            if (b2 != 0) {
                if (b2 == 1) {
                    str3 = "auth-int";
                }
                str4 = str;
                arrayList.add(new org.apache.http.f0.l(str4, str3));
                arrayList.add(new org.apache.http.f0.l("nc", string2));
                arrayList.add(new org.apache.http.f0.l("cnonce", this.l));
            } else {
                str4 = str;
            }
            arrayList.add(new org.apache.http.f0.l("algorithm", strL6));
            if (strL4 != null) {
                arrayList.add(new org.apache.http.f0.l("opaque", strL4));
            }
            for (int i = 0; i < arrayList.size(); i++) {
                org.apache.http.f0.l lVar2 = (org.apache.http.f0.l) arrayList.get(i);
                if (i > 0) {
                    dVar.b(", ");
                }
                String name2 = lVar2.getName();
                org.apache.http.f0.e.f12598a.f(dVar, lVar2, !("nc".equals(name2) || str4.equals(name2) || "algorithm".equals(name2)));
            }
            return new org.apache.http.f0.p(dVar);
        } catch (UnsupportedDigestAlgorithmException unused) {
            throw new AuthenticationException("Unsuppported digest algorithm: " + str5);
        }
    }

    private static MessageDigest p(String str) throws UnsupportedDigestAlgorithmException {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception unused) {
            throw new UnsupportedDigestAlgorithmException("Unsupported algorithm in HTTP Digest authentication: " + str);
        }
    }

    static String q(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i] & 15;
            int i3 = (bArr[i] & 240) >> 4;
            int i4 = i * 2;
            char[] cArr2 = o;
            cArr[i4] = cArr2[i3];
            cArr[i4 + 1] = cArr2[i2];
        }
        return new String(cArr);
    }

    @Override // org.apache.http.impl.auth.a, org.apache.http.auth.k
    public org.apache.http.d a(org.apache.http.auth.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        org.apache.http.j0.a.i(lVar, "Credentials");
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (l("realm") == null) {
            throw new AuthenticationException("missing realm in challenge");
        }
        if (l("nonce") == null) {
            throw new AuthenticationException("missing nonce in challenge");
        }
        m().put("methodname", oVar.l().e());
        m().put("uri", oVar.l().g());
        if (l("charset") == null) {
            m().put("charset", j(oVar));
        }
        return o(lVar, oVar);
    }

    @Override // org.apache.http.impl.auth.a, org.apache.http.auth.c
    public void b(org.apache.http.d dVar) throws MalformedChallengeException {
        super.b(dVar);
        this.i = true;
        if (m().isEmpty()) {
            throw new MalformedChallengeException("Authentication challenge is empty");
        }
    }

    @Override // org.apache.http.auth.c
    public boolean c() {
        if ("true".equalsIgnoreCase(l("stale"))) {
            return false;
        }
        return this.i;
    }

    @Override // org.apache.http.auth.c
    @Deprecated
    public org.apache.http.d d(org.apache.http.auth.l lVar, org.apache.http.o oVar) throws AuthenticationException {
        return a(lVar, oVar, new org.apache.http.i0.a());
    }

    @Override // org.apache.http.auth.c
    public boolean f() {
        return false;
    }

    @Override // org.apache.http.auth.c
    public String g() {
        return "digest";
    }

    @Override // org.apache.http.impl.auth.a
    public String toString() {
        return "DIGEST [complete=" + this.i + ", nonce=" + this.j + ", nc=" + this.k + "]";
    }

    public d() {
        this(org.apache.http.b.f12437b);
    }
}
