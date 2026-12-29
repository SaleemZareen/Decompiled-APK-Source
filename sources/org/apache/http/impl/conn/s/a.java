package org.apache.http.impl.conn.s;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.http.impl.conn.k;

/* JADX INFO: compiled from: AbstractConnPool.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Lock f12746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Set<b> f12747b;

    protected a() {
        org.apache.commons.logging.h.n(getClass());
        this.f12747b = new HashSet();
        new k();
        this.f12746a = new ReentrantLock();
    }
}
