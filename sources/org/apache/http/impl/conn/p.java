package org.apache.http.impl.conn;

/* JADX INFO: compiled from: SchemeRegistryFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class p {
    public static org.apache.http.conn.s.i a() {
        org.apache.http.conn.s.i iVar = new org.apache.http.conn.s.i();
        iVar.d(new org.apache.http.conn.s.e("http", 80, org.apache.http.conn.s.d.i()));
        iVar.d(new org.apache.http.conn.s.e("https", 443, org.apache.http.conn.ssl.f.l()));
        return iVar;
    }
}
