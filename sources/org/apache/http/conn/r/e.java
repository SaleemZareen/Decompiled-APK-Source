package org.apache.http.conn.r;

import java.net.InetAddress;
import org.apache.http.l;

/* JADX INFO: compiled from: RouteInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e {

    /* JADX INFO: compiled from: RouteInfo.java */
    public enum a {
        PLAIN,
        LAYERED
    }

    /* JADX INFO: compiled from: RouteInfo.java */
    public enum b {
        PLAIN,
        TUNNELLED
    }

    int a();

    boolean c();

    InetAddress d();

    boolean e();

    l g(int i);

    l h();

    boolean i();

    l k();
}
