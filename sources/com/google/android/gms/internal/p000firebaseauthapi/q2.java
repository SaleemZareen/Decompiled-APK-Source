package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.t;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class q2<PrimitiveT, KeyProtoT extends t, PublicKeyProtoT extends t> extends z1<PrimitiveT, KeyProtoT> implements x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d2<PublicKeyProtoT> f6046c;

    public q2(r2<KeyProtoT, PublicKeyProtoT> r2Var, d2<PublicKeyProtoT> d2Var, Class<PrimitiveT> cls) {
        super(r2Var, cls);
        this.f6046c = d2Var;
    }

    public final c9 g(bm bmVar) throws GeneralSecurityException {
        try {
            d8 d8VarB = d8.B(bmVar, qm.a());
            k4.j(d8VarB);
            g8 g8VarZ = d8VarB.z();
            this.f6046c.e(g8VarZ);
            a9 a9VarB = c9.B();
            a9VarB.k("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
            a9VarB.s(g8VarZ.f());
            a9VarB.t(b9.ASYMMETRIC_PUBLIC);
            return a9VarB.h();
        } catch (zzzw e2) {
            throw new GeneralSecurityException("expected serialized proto of type ", e2);
        }
    }
}
