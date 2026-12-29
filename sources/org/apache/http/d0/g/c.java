package org.apache.http.d0.g;

import org.apache.http.HttpException;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;
import org.apache.http.c0.e;
import org.apache.http.n;

/* JADX INFO: compiled from: LaxContentLengthStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12563a;

    public c(int i) {
        this.f12563a = i;
    }

    @Override // org.apache.http.c0.e
    public long a(n nVar) throws HttpException {
        long j;
        org.apache.http.j0.a.i(nVar, "HTTP message");
        org.apache.http.d dVarV = nVar.v("Transfer-Encoding");
        if (dVarV != null) {
            try {
                org.apache.http.e[] eVarArrA = dVarV.a();
                int length = eVarArrA.length;
                return (!"identity".equalsIgnoreCase(dVarV.getValue()) && length > 0 && "chunked".equalsIgnoreCase(eVarArrA[length + (-1)].getName())) ? -2L : -1L;
            } catch (ParseException e2) {
                throw new ProtocolException("Invalid Transfer-Encoding header value: " + dVarV, e2);
            }
        }
        if (nVar.v("Content-Length") == null) {
            return this.f12563a;
        }
        org.apache.http.d[] dVarArrA = nVar.A("Content-Length");
        int length2 = dVarArrA.length - 1;
        while (true) {
            if (length2 < 0) {
                j = -1;
                break;
            }
            try {
                j = Long.parseLong(dVarArrA[length2].getValue());
                break;
            } catch (NumberFormatException unused) {
                length2--;
            }
        }
        if (j >= 0) {
            return j;
        }
        return -1L;
    }

    public c() {
        this(-1);
    }
}
