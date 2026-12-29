package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.t;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class z1<PrimitiveT, KeyProtoT extends t> implements x1<PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2<KeyProtoT> f6190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<PrimitiveT> f6191b;

    public z1(d2<KeyProtoT> d2Var, Class<PrimitiveT> cls) {
        if (!d2Var.g().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", d2Var.toString(), cls.getName()));
        }
        this.f6190a = d2Var;
        this.f6191b = cls;
    }

    private final PrimitiveT e(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f6191b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f6190a.e(keyprotot);
        return (PrimitiveT) this.f6190a.f(keyprotot, this.f6191b);
    }

    private final y1<?, KeyProtoT> f() {
        return new y1<>(this.f6190a.i());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x1
    public final c9 a(bm bmVar) throws GeneralSecurityException {
        try {
            t tVarA = f().a(bmVar);
            a9 a9VarB = c9.B();
            a9VarB.k(this.f6190a.b());
            a9VarB.s(tVarA.f());
            a9VarB.t(this.f6190a.c());
            return a9VarB.h();
        } catch (zzzw e2) {
            throw new GeneralSecurityException("Unexpected proto", e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x1
    public final t b(bm bmVar) throws GeneralSecurityException {
        try {
            return f().a(bmVar);
        } catch (zzzw e2) {
            String strValueOf = String.valueOf(this.f6190a.i().a().getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "Failures parsing proto of type ".concat(strValueOf) : new String("Failures parsing proto of type "), e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x1
    public final PrimitiveT c(t tVar) throws GeneralSecurityException {
        String strValueOf = String.valueOf(this.f6190a.a().getName());
        String strConcat = strValueOf.length() != 0 ? "Expected proto of type ".concat(strValueOf) : new String("Expected proto of type ");
        if (this.f6190a.a().isInstance(tVar)) {
            return e(tVar);
        }
        throw new GeneralSecurityException(strConcat);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x1
    public final PrimitiveT d(bm bmVar) throws GeneralSecurityException {
        try {
            return e(this.f6190a.d(bmVar));
        } catch (zzzw e2) {
            String strValueOf = String.valueOf(this.f6190a.a().getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "Failures parsing proto of type ".concat(strValueOf) : new String("Failures parsing proto of type "), e2);
        }
    }
}
