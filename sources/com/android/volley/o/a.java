package com.android.volley.o;

import com.android.volley.AuthFailureError;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.q;

/* JADX INFO: compiled from: AdaptedHttpStack.java */
/* JADX INFO: loaded from: classes.dex */
class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f3069a;

    a(i iVar) {
        this.f3069a = iVar;
    }

    @Override // com.android.volley.o.b
    public h b(com.android.volley.i<?> iVar, Map<String, String> map) throws IOException, AuthFailureError {
        try {
            q qVarA = this.f3069a.a(iVar, map);
            int iC = qVarA.C().c();
            org.apache.http.d[] dVarArrW = qVarA.w();
            ArrayList arrayList = new ArrayList(dVarArrW.length);
            for (org.apache.http.d dVar : dVarArrW) {
                arrayList.add(new com.android.volley.e(dVar.getName(), dVar.getValue()));
            }
            if (qVarA.c() == null) {
                return new h(iC, arrayList);
            }
            long jC = qVarA.c().c();
            if (((int) jC) == jC) {
                return new h(iC, arrayList, (int) qVarA.c().c(), qVarA.c().m());
            }
            throw new IOException("Response too large: " + jC);
        } catch (ConnectTimeoutException e2) {
            throw new SocketTimeoutException(e2.getMessage());
        }
    }
}
