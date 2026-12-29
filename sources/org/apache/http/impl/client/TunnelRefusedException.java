package org.apache.http.impl.client;

import org.apache.http.HttpException;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class TunnelRefusedException extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.q f12682f;

    public TunnelRefusedException(String str, org.apache.http.q qVar) {
        super(str);
        this.f12682f = qVar;
    }

    public org.apache.http.q a() {
        return this.f12682f;
    }
}
