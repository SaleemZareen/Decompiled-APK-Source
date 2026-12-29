package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.t;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class y1<KeyFormatProtoT extends t, KeyProtoT extends t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b2<KeyFormatProtoT, KeyProtoT> f6166a;

    y1(b2<KeyFormatProtoT, KeyProtoT> b2Var) {
        this.f6166a = b2Var;
    }

    final KeyProtoT a(bm bmVar) throws GeneralSecurityException, zzzw {
        t tVarC = this.f6166a.c(bmVar);
        this.f6166a.b(tVarC);
        return this.f6166a.d(tVarC);
    }
}
