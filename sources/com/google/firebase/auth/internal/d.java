package com.google.firebase.auth.internal;

import com.google.firebase.auth.MultiFactorInfo;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.firebase.auth.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzx f7962a;

    public d(zzx zzxVar) {
        com.google.android.gms.common.internal.p.k(zzxVar);
        this.f7962a = zzxVar;
    }

    @Override // com.google.firebase.auth.d
    public final List<MultiFactorInfo> a() {
        return this.f7962a.u2();
    }
}
