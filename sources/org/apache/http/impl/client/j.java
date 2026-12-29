package org.apache.http.impl.client;

/* JADX INFO: compiled from: DefaultConnectionKeepAliveStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements org.apache.http.conn.f {
    @Override // org.apache.http.conn.f
    public long a(org.apache.http.q qVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(qVar, "HTTP response");
        org.apache.http.f0.d dVar = new org.apache.http.f0.d(qVar.p("Keep-Alive"));
        while (dVar.hasNext()) {
            org.apache.http.e eVarB = dVar.b();
            String name = eVarB.getName();
            String value = eVarB.getValue();
            if (value != null && name.equalsIgnoreCase("timeout")) {
                try {
                    return Long.parseLong(value) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
        }
        return -1L;
    }
}
