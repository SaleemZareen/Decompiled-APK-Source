package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.t;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b2<KeyFormatProtoT extends t, KeyT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyFormatProtoT> f5756a;

    public b2(Class<KeyFormatProtoT> cls) {
        this.f5756a = cls;
    }

    public final Class<KeyFormatProtoT> a() {
        return this.f5756a;
    }

    public abstract void b(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;

    public abstract KeyFormatProtoT c(bm bmVar) throws zzzw;

    public abstract KeyT d(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;
}
