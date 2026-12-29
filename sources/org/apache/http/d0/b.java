package org.apache.http.d0;

import org.apache.http.o;
import org.apache.http.q;

/* JADX INFO: compiled from: DefaultConnectionReuseStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements org.apache.http.a {
    private boolean b(o oVar, q qVar) {
        int iC;
        return ((oVar != null && oVar.l().e().equalsIgnoreCase("HEAD")) || (iC = qVar.C().c()) < 200 || iC == 204 || iC == 304 || iC == 205) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (java.lang.Integer.parseInt(r8[0].getValue()) < 0) goto L22;
     */
    @Override // org.apache.http.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.apache.http.q r7, org.apache.http.i0.e r8) {
        /*
            r6 = this;
            java.lang.String r0 = "HTTP response"
            org.apache.http.j0.a.i(r7, r0)
            java.lang.String r0 = "HTTP context"
            org.apache.http.j0.a.i(r8, r0)
            java.lang.String r0 = "http.request"
            java.lang.Object r8 = r8.a(r0)
            org.apache.http.o r8 = (org.apache.http.o) r8
            java.lang.String r0 = "Close"
            java.lang.String r1 = "Connection"
            r2 = 0
            if (r8 == 0) goto L33
            org.apache.http.f0.o r3 = new org.apache.http.f0.o     // Catch: org.apache.http.ParseException -> L32
            org.apache.http.g r4 = r8.p(r1)     // Catch: org.apache.http.ParseException -> L32
            r3.<init>(r4)     // Catch: org.apache.http.ParseException -> L32
        L22:
            boolean r4 = r3.hasNext()     // Catch: org.apache.http.ParseException -> L32
            if (r4 == 0) goto L33
            java.lang.String r4 = r3.d()     // Catch: org.apache.http.ParseException -> L32
            boolean r4 = r0.equalsIgnoreCase(r4)     // Catch: org.apache.http.ParseException -> L32
            if (r4 == 0) goto L22
        L32:
            return r2
        L33:
            org.apache.http.y r3 = r7.C()
            org.apache.http.v r3 = r3.a()
            java.lang.String r4 = "Transfer-Encoding"
            org.apache.http.d r4 = r7.v(r4)
            r5 = 1
            if (r4 == 0) goto L51
            java.lang.String r8 = r4.getValue()
            java.lang.String r4 = "chunked"
            boolean r8 = r4.equalsIgnoreCase(r8)
            if (r8 != 0) goto L6d
            return r2
        L51:
            boolean r8 = r6.b(r8, r7)
            if (r8 == 0) goto L6d
            java.lang.String r8 = "Content-Length"
            org.apache.http.d[] r8 = r7.A(r8)
            int r4 = r8.length
            if (r4 != r5) goto L6c
            r8 = r8[r2]
            java.lang.String r8 = r8.getValue()     // Catch: java.lang.NumberFormatException -> L6c
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L6c
            if (r8 >= 0) goto L6d
        L6c:
            return r2
        L6d:
            org.apache.http.g r8 = r7.p(r1)
            boolean r1 = r8.hasNext()
            if (r1 != 0) goto L7d
            java.lang.String r8 = "Proxy-Connection"
            org.apache.http.g r8 = r7.p(r8)
        L7d:
            boolean r7 = r8.hasNext()
            if (r7 == 0) goto La8
            org.apache.http.f0.o r7 = new org.apache.http.f0.o     // Catch: org.apache.http.ParseException -> La7
            r7.<init>(r8)     // Catch: org.apache.http.ParseException -> La7
            r8 = 0
        L89:
            boolean r1 = r7.hasNext()     // Catch: org.apache.http.ParseException -> La7
            if (r1 == 0) goto La4
            java.lang.String r1 = r7.d()     // Catch: org.apache.http.ParseException -> La7
            boolean r4 = r0.equalsIgnoreCase(r1)     // Catch: org.apache.http.ParseException -> La7
            if (r4 == 0) goto L9a
            return r2
        L9a:
            java.lang.String r4 = "Keep-Alive"
            boolean r1 = r4.equalsIgnoreCase(r1)     // Catch: org.apache.http.ParseException -> La7
            if (r1 == 0) goto L89
            r8 = 1
            goto L89
        La4:
            if (r8 == 0) goto La8
            return r5
        La7:
            return r2
        La8:
            org.apache.http.t r7 = org.apache.http.t.j
            boolean r7 = r3.i(r7)
            r7 = r7 ^ r5
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.d0.b.a(org.apache.http.q, org.apache.http.i0.e):boolean");
    }
}
