package org.apache.http.d0.g;

import org.apache.http.HttpException;
import org.apache.http.ProtocolException;
import org.apache.http.c0.e;
import org.apache.http.n;
import org.apache.http.t;

/* JADX INFO: compiled from: StrictContentLengthStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12564a;

    public d(int i) {
        this.f12564a = i;
    }

    @Override // org.apache.http.c0.e
    public long a(n nVar) throws HttpException {
        org.apache.http.j0.a.i(nVar, "HTTP message");
        org.apache.http.d dVarV = nVar.v("Transfer-Encoding");
        if (dVarV != null) {
            String value = dVarV.getValue();
            if ("chunked".equalsIgnoreCase(value)) {
                if (!nVar.a().i(t.j)) {
                    return -2L;
                }
                throw new ProtocolException("Chunked transfer encoding not allowed for " + nVar.a());
            }
            if ("identity".equalsIgnoreCase(value)) {
                return -1L;
            }
            throw new ProtocolException("Unsupported transfer encoding: " + value);
        }
        org.apache.http.d dVarV2 = nVar.v("Content-Length");
        if (dVarV2 == null) {
            return this.f12564a;
        }
        String value2 = dVarV2.getValue();
        try {
            long j = Long.parseLong(value2);
            if (j >= 0) {
                return j;
            }
            throw new ProtocolException("Negative content length: " + value2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Invalid content length: " + value2);
        }
    }

    public d() {
        this(-1);
    }
}
