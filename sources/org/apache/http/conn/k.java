package org.apache.http.conn;

import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: HttpInetSocketAddress.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class k extends InetSocketAddress {
    private static final long serialVersionUID = -6650701828361907957L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.l f12513f;

    public k(org.apache.http.l lVar, InetAddress inetAddress, int i) {
        super(inetAddress, i);
        org.apache.http.j0.a.i(lVar, "HTTP host");
        this.f12513f = lVar;
    }

    public org.apache.http.l a() {
        return this.f12513f;
    }

    @Override // java.net.InetSocketAddress
    public String toString() {
        return this.f12513f.c() + ":" + getPort();
    }
}
