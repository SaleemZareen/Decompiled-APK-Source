package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g9 f5740a;

    private a2(g9 g9Var) {
        this.f5740a = g9Var;
    }

    public static a2 b(String str, byte[] bArr, int i) {
        ha haVar;
        f9 f9VarB = g9.B();
        f9VarB.k(str);
        f9VarB.s(bm.t(bArr));
        ha haVar2 = ha.UNKNOWN_PREFIX;
        int i2 = i - 1;
        if (i2 == 0) {
            haVar = ha.TINK;
        } else if (i2 != 1) {
            haVar = i2 != 2 ? ha.CRUNCHY : ha.RAW;
        } else {
            haVar = ha.LEGACY;
        }
        f9VarB.t(haVar);
        return new a2(f9VarB.h());
    }

    final g9 a() {
        return this.f5740a;
    }
}
