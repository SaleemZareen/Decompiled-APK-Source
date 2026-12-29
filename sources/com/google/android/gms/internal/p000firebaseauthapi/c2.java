package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2<PrimitiveT, KeyT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<PrimitiveT> f5772a;

    public c2(Class<PrimitiveT> cls) {
        this.f5772a = cls;
    }

    final Class<PrimitiveT> a() {
        return this.f5772a;
    }

    public abstract PrimitiveT b(KeyT keyt) throws GeneralSecurityException;
}
