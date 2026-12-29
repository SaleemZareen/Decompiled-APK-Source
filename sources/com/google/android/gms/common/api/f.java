package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.s;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static <R extends h> e<R> a(R r, d dVar) {
        com.google.android.gms.common.internal.p.l(r, "Result must not be null");
        com.google.android.gms.common.internal.p.b(!r.I0().a2(), "Status code must not be SUCCESS");
        o oVar = new o(dVar, r);
        oVar.k(r);
        return oVar;
    }

    public static e<Status> b(Status status, d dVar) {
        com.google.android.gms.common.internal.p.l(status, "Result must not be null");
        s sVar = new s(dVar);
        sVar.k(status);
        return sVar;
    }
}
