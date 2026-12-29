package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: SystemDefaultDnsResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public class q implements org.apache.http.conn.h {
    @Override // org.apache.http.conn.h
    public InetAddress[] a(String str) throws UnknownHostException {
        return InetAddress.getAllByName(str);
    }
}
