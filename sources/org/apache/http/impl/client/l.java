package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: DefaultHttpRequestRetryHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements org.apache.http.client.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<? extends IOException>> f12700c;

    static {
        new l();
    }

    protected l(int i, boolean z, Collection<Class<? extends IOException>> collection) {
        this.f12698a = i;
        this.f12699b = z;
        this.f12700c = new HashSet();
        Iterator<Class<? extends IOException>> it = collection.iterator();
        while (it.hasNext()) {
            this.f12700c.add(it.next());
        }
    }

    @Override // org.apache.http.client.h
    public boolean a(IOException iOException, int i, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(iOException, "Exception parameter");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        if (i > this.f12698a || this.f12700c.contains(iOException.getClass())) {
            return false;
        }
        Iterator<Class<? extends IOException>> it = this.f12700c.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(iOException)) {
                return false;
            }
        }
        org.apache.http.client.r.a aVarI = org.apache.http.client.r.a.i(eVar);
        org.apache.http.o oVarF = aVarI.f();
        if (c(oVarF)) {
            return false;
        }
        return b(oVarF) || !aVarI.h() || this.f12699b;
    }

    protected boolean b(org.apache.http.o oVar) {
        return !(oVar instanceof org.apache.http.k);
    }

    @Deprecated
    protected boolean c(org.apache.http.o oVar) {
        if (oVar instanceof u) {
            oVar = ((u) oVar).H();
        }
        return (oVar instanceof org.apache.http.client.p.n) && ((org.apache.http.client.p.n) oVar).i();
    }

    public l(int i, boolean z) {
        this(i, z, Arrays.asList(InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class));
    }

    public l() {
        this(3, false);
    }
}
